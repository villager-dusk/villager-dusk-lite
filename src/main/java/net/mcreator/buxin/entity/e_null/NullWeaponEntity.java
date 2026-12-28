package net.mcreator.buxin.entity.e_null;

import java.util.UUID;

/** Ownership shared by Null's summoned tools. */
interface NullWeaponEntity {
    void setNullEntity(NullEntity owner);

    void setNullUUID(UUID ownerId);
}
