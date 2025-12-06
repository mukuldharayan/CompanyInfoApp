package com.example.configurableinfoapp

data class AppConfig(

    val appBar: AppBarConfig = AppBarConfig(),
    val defaultStyles: StyleConfig = StyleConfig(),
    val spacing: SpacingConfig = SpacingConfig(),
    val components: List<ComponentConfig> = emptyList()
)
data class AppBarConfig(
    val title: String = "Configurable Info",
    val backgroundColor: String = "#6200EE",
    val titleColor: String = "#FFFFFF"
)
data class StyleConfig(
    val cardBackground: String = "#FFFFFF",
    val cardCornerRadius: Int = 8,
    val titleTextSizeSp: Int = 18,
    val bodyTextSizeSp: Int = 14,
    val tileBackground: String = "#EEEEEE",
    val tileTextColor: String = "#000000"
)
data class SpacingConfig(
    val cardMarginDp: Int = 8,
    val cardPaddingDp: Int = 12,
    val gridSpacingDp: Int = 8
)
// Component types: "card" or "grid"
data class ComponentConfig(
    val type: String,
    val title: String? = null,
    val description: String? = null,
    val tiles: List<String>? = null,
    val heightDp: Int? = null
)