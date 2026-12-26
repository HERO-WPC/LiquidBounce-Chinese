<script lang="ts">
    import {onMount, tick} from "svelte";
    import type {Module} from "../../../integration/types";
    import {getModules} from "../../../integration/rest";
    import {listen} from "../../../integration/ws";
    import {getTextWidth} from "../../../integration/text_measurement";
    import {flip} from "svelte/animate";
    import {fly} from "svelte/transition";
    import {spaceSeperatedNames} from "../../../theme/theme_config";
    import type {HudArrayListSettings} from "../components";
    import {tModule} from "../../clickgui/localization";
    import {tChoice} from "../../clickgui/setting_localization";

    export let settings: { [name: string]: any };

    let cSettings = settings as HudArrayListSettings;

    type DisplayModule = Module & {
        displayName: string;
        displayTag: string | null;
    };

    let enabledModules: DisplayModule[] = [];

    async function updateEnabledModules() {
        const modules = await getModules();
        const visibleModules = modules.filter(m => m.enabled && !m.hidden);

        const modulesWithWidths = visibleModules.map(module => {
            const displayName = tModule(module.name, $spaceSeperatedNames);
            const displayTag = module.tag == null || !cSettings.showTags
                ? null
                : tChoice(module.tag, $spaceSeperatedNames);
            const fullName = displayTag == null ? displayName : displayName + " " + displayTag;

            return {
                ...module,
                displayName,
                displayTag,
                width: getTextWidth(fullName, "500 14px Inter")
            };
        });

        modulesWithWidths.sort((a, b) => cSettings.order === "Ascending" ? a.width - b.width : b.width - a.width);

        enabledModules = modulesWithWidths;
        await tick();
    }

    $: if (cSettings !== settings) {
        cSettings = settings as HudArrayListSettings;
        updateEnabledModules();
    }

    spaceSeperatedNames.subscribe(async () => {
        await updateEnabledModules();
    });

    onMount(async () => {
        await updateEnabledModules();
    });

    listen("moduleToggle", async () => {
        await updateEnabledModules();
    });

    listen("refreshArrayList", async () => {
        await updateEnabledModules();
    });
</script>

<div class="arraylist">
    {#each enabledModules as {name, displayName, displayTag} (name)}
        <div
                class="module"
                style={cSettings.itemAlignment === "Left" ? "margin-right: auto;" : "margin-left: auto;"}
                animate:flip={{ duration: 200 }}
                transition:fly={{ x: 50, duration: 160 }}
        >
            {displayName}
            {#if displayTag}
                <span class="tag"> {displayTag}</span>
            {/if}
        </div>
    {/each}
</div>

<style lang="scss">

  .module {
    background-color: var(--arraylist-background-color);
    color: var(--arraylist-text-color);
    font-size: 14px;
    border-radius: 4px 0 0 4px;
    padding: 5px 8px;
    border-left: solid 4px var(--arraylist-border-color);
    width: max-content;
    font-weight: 500;
  }

  .tag {
    color: var(--arraylist-tag-color);
  }
</style>
