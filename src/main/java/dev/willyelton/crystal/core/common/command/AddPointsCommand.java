package dev.willyelton.crystal.core.common.command;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import dev.willyelton.crystal.core.common.capability.Capabilities;
import dev.willyelton.crystal.core.common.capability.Levelable;
import dev.willyelton.crystal.core.common.datacomponent.DataComponents;
import net.minecraft.commands.CommandPermissionLevels;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.IntegerArgument;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;

public class AddPointsCommand {
    public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
        LiteralArgumentBuilder<CommandSourceStack> addPointsCommand =
                Commands.literal("add_points")
                        .requires(Commands.hasPermission(CommandPermissionLevels.LEVEL_MODERATORS))
                        .then(Commands.argument("points", IntegerArgument.integer(1))
                                .executes((commandContext) -> addPointsToTool(commandContext, IntegerArgumentType.getInteger(commandContext, "points"))));

        dispatcher.register(addPointsCommand);
    }

    static int addPointsToTool(CommandContext<CommandSourceStack> commandContext, int points) {
        Entity entity = commandContext.getSource().getEntity();

        if (entity instanceof LivingEntity livingEntity) {
            ItemStack stack = livingEntity.getItemInHand(InteractionHand.MAIN_HAND);
            Levelable levelable = stack.getCapability(Capabilities.ITEM_SKILL, livingEntity.level().registryAccess());
            if (levelable != null) {
                DataComponents.addToComponent(stack, DataComponents.SKILL_POINTS, points);
            }
        }

        return 1;
    }
}
