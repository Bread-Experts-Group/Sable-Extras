package org.bread_experts_group.sable_extras.registry.block;

import dev.ryanhcode.sable.api.block.BlockEntitySubLevelActor;
import dev.ryanhcode.sable.api.physics.force.ForceGroups;
import dev.ryanhcode.sable.api.physics.force.QueuedForceGroup;
import dev.ryanhcode.sable.api.physics.handle.RigidBodyHandle;
import dev.ryanhcode.sable.companion.math.JOMLConversion;
import dev.ryanhcode.sable.sublevel.ServerSubLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.phys.Vec3;
import org.bread_experts_group.sable_extras.registry.ModBlockEntities;
import org.joml.Vector3d;

public class RocketEngineBlockEntity extends BlockEntity implements BlockEntitySubLevelActor {
	public static Vector3d ROCKET_VECTOR = new Vector3d();
	public static Vector3d ROCKET_POSITION = new Vector3d();

	public RocketEngineBlockEntity(BlockPos pos, BlockState blockState) {
		super(ModBlockEntities.ROCKET_TYPE.get(), pos, blockState);
	}

	@Override
	public void sable$physicsTick(ServerSubLevel subLevel, RigidBodyHandle handle, double timeStep) {
		int bestSignal = subLevel.getLevel().getBestNeighborSignal(this.getBlockPos());
		double thrustPower = bestSignal / 2.0;

		Direction facing = this.getBlockState().getValue(BlockStateProperties.FACING);
		Vec3 thrustDirection = Vec3.atLowerCornerOf(facing.getNormal());

		ROCKET_POSITION.set(JOMLConversion.atCenterOf(this.getBlockPos()));
		ROCKET_VECTOR.set(thrustDirection.x * thrustPower, thrustDirection.y * thrustPower, thrustDirection.z * thrustPower);

		QueuedForceGroup forceGroup = subLevel.getOrCreateQueuedForceGroup(ForceGroups.PROPULSION.get());
		forceGroup.applyAndRecordPointForce(new Vector3d(ROCKET_POSITION), new Vector3d(ROCKET_VECTOR));
	}
}