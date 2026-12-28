package farn.campfire.listener;

import net.glasslauncher.mods.gcapi3.api.ConfigEntry;

public class CampFireGlassConfig {
    @ConfigEntry(name="Cooking Duration", maxValue = Integer.MAX_VALUE, minValue = 20, multiplayerSynced = true)
    public Integer cookDuration = 600;

    @ConfigEntry(name="Campfire's Smoke")
    public Boolean smoke = true;

    @ConfigEntry(name="Drop Coal when breaking")
    public Boolean dropCoal = true;
}
