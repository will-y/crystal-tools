package dev.willyelton.crystal.core.common.command;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import dev.willyelton.crystal.core.Registration;
import dev.willyelton.crystal.core.common.capability.Levelable;
import dev.willyelton.crystal.core.common.capability.LevelableEntity;
import net.minecraft.commands.CommandPermissionLevels;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.commands.arguments.IntegerArgument;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;

public class AddPointsEntityCommand {
    public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
        LiteralArgumentBuilder<CommandSourceStack> addPointsCommand =
                Commands.literal("add_points_entity")
                        .requires(Commands.hasPermission(CommandPermissionLevels.LEVEL_MODERATORS))
                        .then(Commands.argument("points", IntegerArgument.integer(1))
                                .then(Commands.argument("entity", EntityArgument.entity())
                                        .executes((context -> addPointsToEntity(
                                                context,
                                                IntegerArgument.getInteger(context, "points"),
                                                EntityArgument.getEntity(context, "entity"))))));

        dispatcher.register(addPointsCommand);
    }

    static int addPointsToEntity(CommandContext<CommandSourceStack> commandContext, int points, Entity entity) {
        if (entity instanceof LivingEntity livingEntity) {
            Levelable levelable = LevelableEntity.of(livingEntity, null);

            if (levelable != null) {
                livingEntity.getData(Registration.ENTITY_SKILL).addSkillPoints(points);
                livingEntity.syncData(Registration.ENTITY_SKILL);
            }
        }

        return 1;
    }
}
