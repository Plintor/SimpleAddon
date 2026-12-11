package com.simple.addon.events.genesis;

public class Event {
	private boolean cancelled = false;

	public boolean isCancelled() {
		return cancelled;
	}

	public void setCancelled(boolean cancelled) {
		this.cancelled = cancelled;
	}

	public void cancel() { cancelled = true; }
}
