package com.tminmek.classflow.model

enum class ThemeMode(
    val storageValue: String,
    val label: String
)
{
    DARK("DARK", "Тёмная"),
    LIGHT("LIGHT", "Светлая"),
    SYSTEM("SYSTEM", "Как в системе");

    companion object {
        fun fromStorageValue(value: String?): ThemeMode {
            return values().firstOrNull { it.storageValue == value } ?: DARK
        }
    }
}

enum class ColorPreset(
    val storageValue: String,
    val label: String
+) {
    VICLET("VIOLET", "Liquid Glass — Violet"),
    ALTERNATE("ALTERNATE", "Liquid Glass — Ocean"),
    SUNSET("SUNSET", "Liquid Glass — Sunset"),
    AMBER("AMBER", "Liquid Glass — Amber Gold"),
    EMERALD("EMERALD", "Liquid Glass — Emerald");

    companion object {
        fun fromStorageValue(value: String?): ColorPreset {
            return values().firstOrNull { it.storageValue == value } ?: VIOLET
        }
    }
}
