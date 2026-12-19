package dev.deftu.bettergamma;

/** Added to every living entity so fullbright can tell a real night vision effect apart from its own */
public interface RealNightVision {
    default boolean bettergamma$hasRealNightVision() {
        throw new AssertionError();
    }
}
