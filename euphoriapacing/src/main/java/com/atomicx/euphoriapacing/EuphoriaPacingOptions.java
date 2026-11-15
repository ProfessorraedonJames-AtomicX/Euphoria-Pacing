package com.atomicx.euphoriapacing;

import net.minecraft.client.OptionInstance;
import net.minecraft.network.chat.Component;

/** Options shown in Video Settings. They read and write Euphoria Pacing's config file. */
public final class EuphoriaPacingOptions {
    private EuphoriaPacingOptions() {}

    public static OptionInstance<Boolean> autoQuality() {
        return OptionInstance.createBoolean(
            "options.euphoriapacing.autoQuality",
            OptionInstance.<Boolean>cachedConstantTooltip(Component.translatable("options.euphoriapacing.autoQuality.tooltip")),
            EuphoriaPacingConfig.adaptive,
            EuphoriaPacingConfig::setAdaptive
        );
    }

    public static OptionInstance<Boolean> blockEntityCulling() {
        return OptionInstance.createBoolean(
            "options.euphoriapacing.blockEntityCulling",
            OptionInstance.<Boolean>cachedConstantTooltip(Component.translatable("options.euphoriapacing.blockEntityCulling.tooltip")),
            EuphoriaPacingConfig.blockEntityCulling,
            EuphoriaPacingConfig::setBlockEntityCulling
        );
    }

    public static OptionInstance<Boolean> budgetedUploads() {
        return OptionInstance.createBoolean(
            "options.euphoriapacing.budgetedUploads",
            OptionInstance.<Boolean>cachedConstantTooltip(Component.translatable("options.euphoriapacing.budgetedUploads.tooltip")),
            EuphoriaPacingConfig.budgetedUploads,
            EuphoriaPacingConfig::setBudgetedUploads
        );
    }
}
