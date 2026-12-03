package pl.kacpermajkowski.ChunkyPlots.base;

import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;
import org.bukkit.Location;

public record ChunkPos(int x, int z) {
    public ChunkPos subtract(ChunkPos other){
        return new ChunkPos(x - other.x , z - other.z);
    }

    public static ChunkPos fromLocation(Location loc){
       return new ChunkPos(loc.getBlockX() >> 4, loc.getBlockZ() >> 4);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;

        if (o == null || getClass() != o.getClass()) return false;

        ChunkPos chunkPos = (ChunkPos) o;

        return new EqualsBuilder().append(x, chunkPos.x).append(z, chunkPos.z).isEquals();
    }

    @Override
    public int hashCode() {
        return new HashCodeBuilder(17, 37).append(x).append(z).toHashCode();
    }
}
