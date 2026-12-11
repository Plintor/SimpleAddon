package com.simple.addon.utils.cunny;

import meteordevelopment.meteorclient.MeteorClient;

public class UtilityEvent {
    public UtilityEvent() {
        MeteorClient.EVENT_BUS.subscribe(this);
    }
}
