package com.simple.addon.utils.misc;

import org.joml.Quaternionf;

public final class Quaternions {
    private Quaternions() {}

    public static Quaternionf axisDeg(float degrees, float x, float y, float z) {
        return new Quaternionf().rotationAxis((float) Math.toRadians(degrees), x, y, z);
    }

    public static Quaternionf degX(float degrees) {
        return new Quaternionf().rotationX((float) Math.toRadians(degrees));
    }

    public static Quaternionf degY(float degrees) {
        return new Quaternionf().rotationY((float) Math.toRadians(degrees));
    }

    public static Quaternionf degZ(float degrees) {
        return new Quaternionf().rotationZ((float) Math.toRadians(degrees));
    }

    public static Quaternionf degNegX(float degrees) {
        return new Quaternionf().rotationX((float) Math.toRadians(-degrees));
    }

    public static Quaternionf degNegY(float degrees) {
        return new Quaternionf().rotationY((float) Math.toRadians(-degrees));
    }

    public static Quaternionf degNegZ(float degrees) {
        return new Quaternionf().rotationZ((float) Math.toRadians(-degrees));
    }

    public static Quaternionf radX(float radians) {
        return new Quaternionf().rotationX(radians);
    }

    public static Quaternionf radY(float radians) {
        return new Quaternionf().rotationY(radians);
    }

    public static Quaternionf radZ(float radians) {
        return new Quaternionf().rotationZ(radians);
    }

    public static Quaternionf radNegX(float radians) {
        return new Quaternionf().rotationX(-radians);
    }

    public static Quaternionf radNegY(float radians) {
        return new Quaternionf().rotationY(-radians);
    }

    public static Quaternionf radNegZ(float radians) {
        return new Quaternionf().rotationZ(-radians);
    }
}
