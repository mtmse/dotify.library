package org.daisy.dotify.formatter.impl.core;

import org.daisy.dotify.api.formatter.BlockProperties;
import org.daisy.dotify.formatter.impl.search.BlockAddress;

class AncestorContext {
    private final BlockProperties blockProperties;
    private final Integer volumeKeepPriority;
    private int listIterator;
    // the address of the first Block created for this OBFL block, which identifies the OBFL block
    private BlockAddress firstBlockAddress;

    AncestorContext(BlockProperties props, Integer volumeKeep) {
        this.blockProperties = props;
        this.volumeKeepPriority = volumeKeep;
        this.listIterator = 0;
        this.firstBlockAddress = null;
    }

    public BlockProperties getBlockProperties() {
        return blockProperties;
    }

    public Integer getVolumeKeepPriority() {
        return volumeKeepPriority;
    }

    public int nextListNumber() {
        listIterator++;
        return listIterator;
    }

    public void setListNumber(int value) {
        listIterator = value;
    }

    public BlockAddress getFirstBlockAddress() {
        return firstBlockAddress;
    }

    public void setFirstBlockAddress(BlockAddress value) {
        firstBlockAddress = value;
    }
}
