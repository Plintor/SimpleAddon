package com.simple.addon.utils.cunny;

import java.text.ParseException;

@FunctionalInterface
public interface ParseMethod {
    String getValue(String... args) throws ParseException;
}
