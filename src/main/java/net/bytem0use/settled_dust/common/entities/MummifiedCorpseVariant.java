package net.bytem0use.settled_dust.common.entities;

import java.util.Arrays;
import java.util.Comparator;

public enum MummifiedCorpseVariant {
    REGULAR(0),
    WARRIOR(1),
    PINK(2),
    BROWN(3);

    private static final MummifiedCorpseVariant[] BY_ID = Arrays.stream(values()).sorted(
            Comparator.comparingInt(MummifiedCorpseVariant::getId)).toArray(MummifiedCorpseVariant[]::new);
    private final int id;

    MummifiedCorpseVariant(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public static MummifiedCorpseVariant byId(int id) {
        return BY_ID[id % BY_ID.length];
    }
}
