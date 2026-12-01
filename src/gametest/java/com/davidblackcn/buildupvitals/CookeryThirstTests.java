package com.davidblackcn.buildupvitals;

import com.davidblackcn.buildupvitals.compat.kaleidoscope.common.CuisineEffectBudget;
import com.davidblackcn.buildupvitals.data.loader.FoodProfileLoader;
import com.thirstwastaken2.api.ThirstApi;
import com.thirstwastaken2.config.ThirstConfig;
import com.thirstwastaken2.data.DataPackDrinks;
import com.thirstwastaken2.data.ThirstData;
import com.thirstwastaken2.data.ThirstManager;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;

final class CookeryThirstTests {
    static void exerciseSkewers(GameTestHelper helper, List<String> names) {
        var snapshot = FoodProfileLoader.snapshot(helper.getLevel().getServer());
        var player = RecoveryGameTests.player(helper);
        for (String name : names) {
            var stack = CookeryGameTests.food(name);
            var id = BuiltInRegistries.ITEM.getKey(stack.getItem());
            var hydration = snapshot.resolve(id).profile().hydration();
            int[] amounts = {hydration.thirst(), hydration.quenched()};
            helper.assertTrue(Arrays.equals(DataPackDrinks.get(stack.getItem()), amounts), "Native drinks entry: " + id);
            int[] effective = hydration.thirst() == 0 && hydration.quenched() == 0 ? null : amounts;
            helper.assertTrue(Arrays.equals(ThirstApi.thirstValues(stack), effective), "Native thirst values: " + id);
            ThirstTestSupport.consume(player, stack, 5, 0, 5 + hydration.thirst(), hydration.quenched());
        }

        var config = ThirstConfig.get();
        var originalFoods = config.foods;
        try {
            config.foods = new HashMap<>(originalFoods);
            config.foods.put("kaleidoscope_cookery:apple_skewer", new int[]{7, 3});
            ThirstApi.clearCache();
            ThirstTestSupport.consume(player, CookeryGameTests.food("apple_skewer"), 5, 0, 12, 3);
        } finally {
            config.foods = originalFoods;
            ThirstApi.clearCache();
        }
    }

    static void exercise(GameTestHelper helper) {
        FarmersDelightThirstTests.exercise(helper, "kaleidoscope_cookery");
        for (var entry : CookeryGameTests.inventory()) {
            var row = entry.getAsJsonObject(); int count = row.get("bites").getAsInt(); if (count == 0) continue;
            var stack = CookeryGameTests.food(row.get("id").getAsString());
            var block = (com.github.ysbbbbbb.kaleidoscopecookery.block.food.FoodBiteBlock) ((BlockItem) stack.getItem()).getBlock();
            var values = FoodProfileLoader.snapshot(helper.getLevel().getServer()).resolve(BuiltInRegistries.ITEM.getKey(stack.getItem())).profile().hydration();
            var p = RecoveryGameTests.player(helper); var pos = helper.absolutePos(new BlockPos(1,2,1));
            for (int bite = 0; bite < count; bite++) {
                ThirstManager.set(p, new ThirstData(10,0,0,true)); p.getFoodData().setFoodLevel(0);
                var state = block.defaultBlockState().setValue(block.getBites(), bite); helper.getLevel().setBlock(pos, state, 2);
                block.useWithoutItem(state, helper.getLevel(), pos, p, new BlockHitResult(Vec3.atCenterOf(pos), Direction.UP, pos, false));
                helper.assertTrue(ThirstApi.thirst(p) == 10 + CuisineEffectBudget.portion(values.thirst(),bite,count)
                        && ThirstApi.quenched(p) == CuisineEffectBudget.portion(values.quenched(),bite,count), "Hydration per actual bite: " + row.get("id"));
            }
        }
    }
}
