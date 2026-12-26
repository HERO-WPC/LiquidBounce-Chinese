<script lang="ts">
    import {
        deleteScreen,
        getAccounts,
        loginToAccount as loginToAccountRest,
        orderAccounts,
        removeAccount as restRemoveAccount,
        restoreSession,
        setAccountFavorite
    } from "../../../integration/rest.js";
    import BottomButtonWrapper from "../common/buttons/BottomButtonWrapper.svelte";
    import SwitchSetting from "../common/setting/SwitchSetting.svelte";
    import OptionBar from "../common/optionbar/OptionBar.svelte";
    import MenuListItem from "../common/menulist/MenuListItem.svelte";
    import ButtonContainer from "../common/buttons/ButtonContainer.svelte";
    import MenuListItemTag from "../common/menulist/MenuListItemTag.svelte";
    import MenuList from "../common/menulist/MenuList.svelte";
    import IconTextButton from "../common/buttons/IconTextButton.svelte";
    import Search from "../common/Search.svelte";
    import MenuListItemButton from "../common/menulist/MenuListItemButton.svelte";
    import type {Account} from "../../../integration/types";
    import {onMount, tick} from "svelte";
    import MultiSelect from "../common/setting/select/MultiSelect.svelte";
    import AddAccountModal from "./addaccount/AddAccountModal.svelte";
    import {listen} from "../../../integration/ws";
    import {notification} from "../common/header/notification_store";
    import type {
        AccountManagerAdditionEvent,
        AccountManagerLoginEvent,
    } from "../../../integration/events.js";
    import DirectLoginModal from "./directLogin/DirectLoginModal.svelte";
    import {tChoice} from "../../clickgui/setting_localization";

    let premiumOnly = false;
    let favoritesOnly = false;
    let accountTypes = ["Mojang", "TheAltening"];
    let accounts: Account[] = [];
    let renderedAccounts: Account[] = [];
    let searchQuery = "";

    let addAccountModalVisible = false;
    let directLoginModalVisible = false;

    $: {
        let filteredAccounts = accounts;
        if (premiumOnly) {
            filteredAccounts = filteredAccounts.filter(a => a.type !== "Cracked");
        }
        if (favoritesOnly) {
            filteredAccounts = filteredAccounts.filter(a => a.favorite);
        }
        if (!accountTypes.includes("Mojang")) {
            filteredAccounts = filteredAccounts.filter(a => a.type !== "Cracked" && a.type !== "Microsoft")
        }
        if (!accountTypes.includes("TheAltening")) {
            filteredAccounts = filteredAccounts.filter(a => a.type !== "TheAltening")
        }
        if (searchQuery) {
            filteredAccounts = filteredAccounts.filter(a => a.username.toLowerCase().includes(searchQuery.toLowerCase()));
        }
        renderedAccounts = filteredAccounts;
    }
    $: validAccounts = renderedAccounts.filter(account => !account.invalid);

    async function refreshAccounts() {
        accounts = await getAccounts();
    }

    onMount(refreshAccounts);

    function handleSearch(e: CustomEvent<{ query: string }>) {
        searchQuery = e.detail.query;
    }

    async function handleAccountSort(e: CustomEvent<{ newOrder: number[]; complete: () => void }>) {
        try {
            await orderAccounts(e.detail.newOrder);
            await refreshAccounts();
        } finally {
            e.detail.complete();
        }
    }

    async function removeAccount(id: number) {
        await restRemoveAccount(id);
        await refreshAccounts();
    }

    async function loginToRandomAccount() {
        await refreshAccounts();
        await tick();
        const account = validAccounts[Math.floor(Math.random() * validAccounts.length)];
        if (account) {
            await loginToAccount(account.id);
        }
    }

    async function toggleFavorite(index: number, favorite: boolean) {
        await setAccountFavorite(index, favorite);
        await refreshAccounts();
    }

    async function loginToAccount(id: number) {
        notification.set({
            title: "账户管理",
            message: "正在登录...",
            error: false
        });
        await loginToAccountRest(id);
    }

    listen("accountManagerAddition", (e: AccountManagerAdditionEvent) => {
        addAccountModalVisible = false;
        refreshAccounts();
    });

    listen("accountManagerLogin", (e: AccountManagerLoginEvent) => {
        directLoginModalVisible = false;
        refreshAccounts();
    });

</script>

<DirectLoginModal bind:visible={directLoginModalVisible}/>

<AddAccountModal bind:visible={addAccountModalVisible}/>

<OptionBar>
    <Search on:search={handleSearch}/>
    <SwitchSetting title="仅正版账户" bind:value={premiumOnly}/>
    <SwitchSetting title="仅收藏" bind:value={favoritesOnly}/>
    <MultiSelect title="账户类型" options={["Mojang", "TheAltening"]} bind:values={accountTypes}/>
</OptionBar>

<MenuList sortable={accounts.length === renderedAccounts.length} elementCount={accounts.length}
          on:sort={handleAccountSort}>
    {#each renderedAccounts as account}
        <MenuListItem
                image={account.avatar}
                title={account.username}
                favorite={account.favorite}
                dimmed={account.invalid}
                on:dblclick={() => loginToAccount(account.id)}>
            <svelte:fragment slot="subtitle">
                <pre class="uuid">{account.uuid}</pre>
            </svelte:fragment>

            <svelte:fragment slot="tag">
                <MenuListItemTag text={tChoice(account.type)}/>
                {#if account.invalid}
                    <MenuListItemTag text="无效" variant="error"/>
                {/if}
            </svelte:fragment>

            <svelte:fragment slot="active-visible">
                <MenuListItemButton title="删除" icon="trash" on:click={() => removeAccount(account.id)}/>
                <MenuListItemButton title="收藏" icon={account.favorite ? "favorite-filled" : "favorite" }
                                     on:click={() => toggleFavorite(account.id, !account.favorite)}/>
            </svelte:fragment>

            <svelte:fragment slot="always-visible">
                <MenuListItemButton title="登录" icon="play" on:click={() => loginToAccount(account.id)}/>
            </svelte:fragment>
        </MenuListItem>
    {/each}
</MenuList>

<BottomButtonWrapper>
    <ButtonContainer>
        <IconTextButton icon="icon-plus-circle.svg" title="添加" on:click={() => addAccountModalVisible = true}/>
        <IconTextButton icon="icon-plane.svg" title="直连" on:click={() => directLoginModalVisible = true}/>
        <IconTextButton icon="icon-random.svg" disabled={validAccounts.length === 0} title="随机"
                        on:click={loginToRandomAccount}/>
        <IconTextButton icon="icon-refresh.svg" title="恢复会话" on:click={restoreSession}/>
    </ButtonContainer>

    <ButtonContainer>
        <IconTextButton icon="icon-back.svg" title="返回" on:click={() => deleteScreen()}/>
    </ButtonContainer>
</BottomButtonWrapper>

<style lang="scss">
  .uuid {
    font-family: monospace;
  }
</style>
