package hu.kisspd.paterzitemz;

import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.*;
import net.minecraft.world.item.equipment.ArmorMaterial;
import net.minecraft.world.item.equipment.ArmorType;
import net.minecraft.world.item.equipment.EquipmentAsset;
import net.minecraft.world.item.equipment.EquipmentAssets;

import java.util.Map;
import java.util.function.Function;

public class ModItems {
    public static <T extends Item> T register(String name, Function<Item.Properties, T> itemFactory, Item.Properties settings) {
        ResourceKey<Item> itemKey = ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(PaterzItemz.MOD_ID, name));
        T item = itemFactory.apply(settings.setId(itemKey));
        Registry.register(BuiltInRegistries.ITEM, itemKey, item);

        return item;
    }

    public static final TagKey<Item> REPAIRS_BRONZE_TOOLS = TagKey.create(
            BuiltInRegistries.ITEM.key(),
            Identifier.fromNamespaceAndPath(PaterzItemz.MOD_ID, "repairs_bronze_tools")
    );

    public static final ToolMaterial BRONZE_TOOL_MATERIAL = new ToolMaterial(
            BlockTags.INCORRECT_FOR_IRON_TOOL,
            950,
            6.0F,
            3.0F,
            18,
            REPAIRS_BRONZE_TOOLS
    );
    public static final TagKey<Item> REPAIRS_STEEL_TOOLS = TagKey.create(
            BuiltInRegistries.ITEM.key(),
            Identifier.fromNamespaceAndPath(PaterzItemz.MOD_ID, "repairs_steel_tools")
    );

    public static final ToolMaterial STEEL_TOOL_MATERIAL = new ToolMaterial(
            BlockTags.INCORRECT_FOR_IRON_TOOL,
            1250,
            8.0F,
            4.0F,
            18,
            REPAIRS_STEEL_TOOLS
    );
    public static final TagKey<Item> REPAIRS_ALLOY_TOOLS = TagKey.create(
            BuiltInRegistries.ITEM.key(),
            Identifier.fromNamespaceAndPath(PaterzItemz.MOD_ID, "repairs_alloy_tools")
    );

    public static final ToolMaterial ALLOY_TOOL_MATERIAL = new ToolMaterial(
            BlockTags.INCORRECT_FOR_IRON_TOOL,
            11000,
            9.0F,
            5.0F,
            18,
            REPAIRS_ALLOY_TOOLS
    );
    public static final TagKey<Item> REPAIRS_PIG_IRON_TOOLS = TagKey.create(
            BuiltInRegistries.ITEM.key(),
            Identifier.fromNamespaceAndPath(PaterzItemz.MOD_ID, "repairs_pig_iron_tools")
    );

    public static final ToolMaterial PIG_IRON_TOOL_MATERIAL = new ToolMaterial(
            BlockTags.INCORRECT_FOR_IRON_TOOL,
            950,
            8.0F,
            4.0F,
            18,
            REPAIRS_PIG_IRON_TOOLS
    );

    public static final TagKey<Item> REPAIRS_MOLTEN_TOOLS = TagKey.create(
            BuiltInRegistries.ITEM.key(),
            Identifier.fromNamespaceAndPath(PaterzItemz.MOD_ID, "repairs_molten_tools")
    );
    public static final ToolMaterial MOLTEN_TOOL_MATERIAL = new ToolMaterial(
            BlockTags.INCORRECT_FOR_IRON_TOOL,
            11000,
            8.0F,
            6.0F,
            18,
            REPAIRS_MOLTEN_TOOLS
    );

    public static final TagKey<Item> REPAIRS_UNIQUE_TOOLS = TagKey.create(
            BuiltInRegistries.ITEM.key(),
            Identifier.fromNamespaceAndPath(PaterzItemz.MOD_ID, "repairs_unique_tools")
    );
    public static final ToolMaterial UNIQUE_TOOL_MATERIAL = new ToolMaterial(
            BlockTags.INCORRECT_FOR_IRON_TOOL,
            11000,
            8.0F,
            6.0F,
            18,
            REPAIRS_UNIQUE_TOOLS
    );

    public static final Item BRONZE_INGOT = register("bronze_ingot", Item::new, new Item.Properties());
    public static final Item TIN_INGOT = register("tin_ingot", Item::new, new Item.Properties());
    public static final Item STEEL_INGOT = register("steel_ingot", Item::new, new Item.Properties());
    public static final Item ALLOY_INGOT = register("alloy_ingot", Item::new, new Item.Properties());
    public static final Item PIG_IRON_INGOT = register("pig_iron_ingot", Item::new, new Item.Properties());

    public static final Item RAW_SQUID_RING = register("raw_squid_ring", Item::new, new Item.Properties());
    public static final Item COOKED_SQUID_RING = register(
            "cooked_squid_ring",
            Item::new,
            new Item.Properties().food(
                    new FoodProperties.Builder()
                            .nutrition(5)
                            .saturationModifier(0.6F)
                            .build()
            )
    );
    public static final Item COOKED_TROPICAL_FISH = register(
            "cooked_tropical_fish",
            Item::new,
            new Item.Properties().food(
                    new FoodProperties.Builder()
                            .nutrition(5)
                            .saturationModifier(0.6F)
                            .build()
            )
    );
    public static final Item GRUEL = register(
            "gruel",
            GruelItem::new,
            new Item.Properties()
                    .stacksTo(64)
                    .food(
                            new FoodProperties.Builder()
                                    .nutrition(5)
                                    .saturationModifier(0.6F)
                                    .build()
                    )
    );

    public static final Item RAW_BRONZE = register("raw_bronze", Item::new, new Item.Properties());
    public static final Item RAW_TIN = register("raw_tin", Item::new, new Item.Properties());
    public static final Item RAW_STEEL = register("raw_steel", Item::new, new Item.Properties());
    public static final Item RAW_ALLOY = register("raw_alloy", Item::new, new Item.Properties());
    public static final Item RAW_PIG_IRON = register("raw_pig_iron", Item::new, new Item.Properties());

    public static final Item BRONZE_UPGRADE_KIT = register("bronze_upgrade_kit", Item::new, new Item.Properties());
    public static final Item STEEL_UPGRADE_KIT = register("steel_upgrade_kit", Item::new, new Item.Properties());
    public static final Item ALLOY_UPGRADE_KIT = register("alloy_upgrade_kit", Item::new, new Item.Properties());
    public static final Item MOLTEN_UPGRADE_KIT = register("molten_upgrade_kit", Item::new, new Item.Properties());
    public static final Item PIG_IRON_UPGRADE_KIT = register("pig_iron_upgrade_kit", Item::new, new Item.Properties());
    public static final Item RECURVED_BOW_UPGRADE_KIT = register("recurved_bow_upgrade_kit", Item::new, new Item.Properties());

    public static final Item OXIDIZED_COPPER_INGOT = register("oxidized_copper_ingot", Item::new, new Item.Properties());

    public static final Item BRONZE_SWORD = register(
            "bronze_sword",
            Item::new,
            new Item.Properties().sword(BRONZE_TOOL_MATERIAL, 2.0f, -2.4f)
    );
    public static final Item STEEL_SWORD = register(
            "steel_sword",
            Item::new,
            new Item.Properties().sword(STEEL_TOOL_MATERIAL, 2.0f, -2.4f)
    );
    public static final Item ALLOY_SWORD = register(
            "alloy_sword",
            Item::new,
            new Item.Properties().sword(ALLOY_TOOL_MATERIAL, 2.0f, -2.4f)
    );
    public static final Item PIG_IRON_SWORD = register(
            "pig_iron_sword",
            Item::new,
            new Item.Properties().sword(PIG_IRON_TOOL_MATERIAL, 2.0f, -2.4f)
    );
    public static final Item MOLTEN_SWORD = register(
            "molten_sword",
            Item::new,
            new Item.Properties().sword(MOLTEN_TOOL_MATERIAL, 2.0f, -2.4f)
    );
    public static final Item OLD_BLADE = register(
            "old_blade",
            Item::new,
            new Item.Properties().sword(UNIQUE_TOOL_MATERIAL, 2.0f, -2.4f)
    );
    public static final Item BLOODFORGE_BLADE = register(
            "bloodforge_blade",
            Item::new,
            new Item.Properties().sword(UNIQUE_TOOL_MATERIAL, 2.0f, -2.4f)
    );
    public static final Item BLOODFORGE_KATANA = register(
            "bloodforge_katana",
            Item::new,
            new Item.Properties().sword(UNIQUE_TOOL_MATERIAL, 2.0f, -2.4f)
    );
    public static final Item STORMBRINGER = register(
            "stormbringer",
            Item::new,
            new Item.Properties().sword(UNIQUE_TOOL_MATERIAL, 2.0f, -2.4f)
    );
    public static final Item STORMSOUL = register(
            "stormsoul",
            Item::new,
            new Item.Properties().sword(UNIQUE_TOOL_MATERIAL, 2.0f, -2.4f)
    );
    public static final Item RECURVED_BOW = register(
            "recurved_bow",
            RecurvedBowItem::new,
            new Item.Properties().durability(768).enchantable(1)
    );

    public static final Item BRONZE_PICKAXE = register(
            "bronze_pickaxe",
            Item::new,
            new Item.Properties().pickaxe(BRONZE_TOOL_MATERIAL, 0.0f, -2.8f)
    );
    public static final Item STEEL_PICKAXE = register(
            "steel_pickaxe",
            Item::new,
            new Item.Properties().pickaxe(STEEL_TOOL_MATERIAL, 0.0f, -2.8f)
    );
    public static final Item ALLOY_PICKAXE = register(
            "alloy_pickaxe",
            Item::new,
            new Item.Properties().pickaxe(ALLOY_TOOL_MATERIAL, 0.0f, -2.8f)
    );
    public static final Item PIG_IRON_PICKAXE = register(
            "pig_iron_pickaxe",
            Item::new,
            new Item.Properties().pickaxe(PIG_IRON_TOOL_MATERIAL, 0.0f, -2.8f)
    );

    public static final Item BRONZE_AXE = register(
            "bronze_axe",
            settings -> new AxeItem(BRONZE_TOOL_MATERIAL, 5.0F, -3.1F, settings),
            new Item.Properties()
                    .axe(BRONZE_TOOL_MATERIAL, 5.0F, -3.1F)
                    .durability(950)
                    .enchantable(1)
    );

    public static final Item STEEL_AXE = register(
            "steel_axe",
            settings -> new AxeItem(STEEL_TOOL_MATERIAL, 4.0F, -3.0F, settings),
            new Item.Properties()
                    .axe(STEEL_TOOL_MATERIAL, 4.0F, -3.0F)
                    .durability(1250)
                    .enchantable(1)
    );
    public static final Item ALLOY_AXE = register(
            "alloy_axe",
            settings -> new AxeItem(ALLOY_TOOL_MATERIAL, 4.0F, -3.0F, settings),
            new Item.Properties()
                    .axe(ALLOY_TOOL_MATERIAL, 4.0F, -3.0F)
                    .durability(11000)
                    .enchantable(1)
    );
    public static final Item PIG_IRON_AXE = register(
            "pig_iron_axe",
            settings -> new AxeItem(PIG_IRON_TOOL_MATERIAL, 4.0F, -3.0F, settings),
            new Item.Properties()
                    .axe(PIG_IRON_TOOL_MATERIAL, 4.0F, -3.0F)
                    .durability(950)
                    .enchantable(1)
    );

    public static final Item BRONZE_SHOVEL = register(
            "bronze_shovel",
            settings -> new ShovelItem(BRONZE_TOOL_MATERIAL, 0.5F, -3.0F, settings),
            new Item.Properties()
                    .shovel(BRONZE_TOOL_MATERIAL, 0.5F, -3.0F)
                    .durability(950)
                    .enchantable(1)
    );
    public static final Item STEEL_SHOVEL = register(
            "steel_shovel",
            settings -> new ShovelItem(STEEL_TOOL_MATERIAL, 0.5F, -3.0F, settings),
            new Item.Properties()
                    .shovel(STEEL_TOOL_MATERIAL, 0.5F, -3.0F)
                    .durability(1250)
                    .enchantable(1)
    );
    public static final Item ALLOY_SHOVEL = register(
            "alloy_shovel",
            settings -> new ShovelItem(ALLOY_TOOL_MATERIAL, 0.5F, -3.0F, settings),
            new Item.Properties()
                    .shovel(ALLOY_TOOL_MATERIAL, 0.5F, -3.0F)
                    .durability(11000)
                    .enchantable(1)
    );
    public static final Item PIG_IRON_SHOVEL = register(
            "pig_iron_shovel",
            settings -> new ShovelItem(PIG_IRON_TOOL_MATERIAL, 0.5F, -3.0F, settings),
            new Item.Properties()
                    .shovel(PIG_IRON_TOOL_MATERIAL, 0.5F, -3.0F)
                    .durability(950)
                    .enchantable(1)
    );

    public static final Item BRONZE_HOE = register(
            "bronze_hoe",
            settings -> new HoeItem(BRONZE_TOOL_MATERIAL, -3.0F, -1.0F, settings),
            new Item.Properties()
                    .hoe(BRONZE_TOOL_MATERIAL, -3.0F, -1.0F)
                    .durability(950)
                    .enchantable(1)
    );
    public static final Item STEEL_HOE = register(
            "steel_hoe",
            settings -> new HoeItem(STEEL_TOOL_MATERIAL, -4.0F, 0.0F, settings),
            new Item.Properties()
                    .hoe(STEEL_TOOL_MATERIAL, -4.0F, 0.0F)
                    .durability(1250)
                    .enchantable(1)
    );
    public static final Item ALLOY_HOE = register(
            "alloy_hoe",
            settings -> new HoeItem(ALLOY_TOOL_MATERIAL, -5.0F, 0.0F, settings),
            new Item.Properties()
                    .hoe(ALLOY_TOOL_MATERIAL, -5.0F, 0.0F)
                    .durability(11000)
                    .enchantable(1)
    );
    public static final Item PIG_IRON_HOE = register(
            "pig_iron_hoe",
            settings -> new HoeItem(PIG_IRON_TOOL_MATERIAL, -4.0F, 0.0F, settings),
            new Item.Properties()
                    .hoe(PIG_IRON_TOOL_MATERIAL, -4.0F, 0.0F)
                    .durability(950)
                    .enchantable(1)
    );

    public static final int BRONZE_ARMOR_BASE_DURABILITY = 55;

    public static final ResourceKey<EquipmentAsset> BRONZE_ARMOR_MATERIAL_KEY = ResourceKey.create(EquipmentAssets.ROOT_ID, Identifier.fromNamespaceAndPath(PaterzItemz.MOD_ID, "bronze"));
    public static final TagKey<Item> REPAIRS_BRONZE_ARMOR = TagKey.create(BuiltInRegistries.ITEM.key(), Identifier.fromNamespaceAndPath(PaterzItemz.MOD_ID, "repairs_bronze_armor"));

    public static final ArmorMaterial BRONZE_ARMOR_MATERIAL = new ArmorMaterial(
            BRONZE_ARMOR_BASE_DURABILITY,
            Map.of(
                    ArmorType.HELMET, 2,
                    ArmorType.CHESTPLATE, 6,
                    ArmorType.LEGGINGS, 4,
                    ArmorType.BOOTS, 2
            ),
            5,
            SoundEvents.ARMOR_EQUIP_IRON,
            0.0F,
            0.0F,
            REPAIRS_BRONZE_ARMOR,
            BRONZE_ARMOR_MATERIAL_KEY
    );

    public static final Item BRONZE_HELMET = register(
            "bronze_helmet",
            Item::new,
            new Item.Properties()
                    .humanoidArmor(BRONZE_ARMOR_MATERIAL, ArmorType.HELMET)
                    .durability(ArmorType.HELMET.getDurability(BRONZE_ARMOR_BASE_DURABILITY))
    );

    public static final Item BRONZE_CHESTPLATE = register(
            "bronze_chestplate",
            Item::new,
            new Item.Properties()
                    .humanoidArmor(BRONZE_ARMOR_MATERIAL, ArmorType.CHESTPLATE)
                    .durability(ArmorType.CHESTPLATE.getDurability(BRONZE_ARMOR_BASE_DURABILITY))
    );

    public static final Item BRONZE_LEGGINGS = register(
            "bronze_leggings",
            Item::new,
            new Item.Properties()
                    .humanoidArmor(BRONZE_ARMOR_MATERIAL, ArmorType.LEGGINGS)
                    .durability(ArmorType.LEGGINGS.getDurability(BRONZE_ARMOR_BASE_DURABILITY))
    );

    public static final Item BRONZE_BOOTS = register(
            "bronze_boots",
            Item::new,
            new Item.Properties()
                    .humanoidArmor(BRONZE_ARMOR_MATERIAL, ArmorType.BOOTS)
                    .durability(ArmorType.BOOTS.getDurability(BRONZE_ARMOR_BASE_DURABILITY))
    );

    public static final int STEEL_ARMOR_BASE_DURABILITY = 75;

    public static final ResourceKey<EquipmentAsset> STEEL_ARMOR_MATERIAL_KEY = ResourceKey.create(EquipmentAssets.ROOT_ID, Identifier.fromNamespaceAndPath(PaterzItemz.MOD_ID, "steel"));
    public static final TagKey<Item> REPAIRS_STEEL_ARMOR = TagKey.create(BuiltInRegistries.ITEM.key(), Identifier.fromNamespaceAndPath(PaterzItemz.MOD_ID, "repairs_steel_armor"));

    public static final ArmorMaterial STEEL_ARMOR_MATERIAL = new ArmorMaterial(
            STEEL_ARMOR_BASE_DURABILITY,
            Map.of(
                    ArmorType.HELMET, 3,
                    ArmorType.CHESTPLATE, 7,
                    ArmorType.LEGGINGS, 5,
                    ArmorType.BOOTS, 3
            ),
            5,
            SoundEvents.ARMOR_EQUIP_IRON,
            0.0F,
            0.0F,
            REPAIRS_STEEL_ARMOR,
            STEEL_ARMOR_MATERIAL_KEY
    );

    public static final Item STEEL_HELMET = register(
            "steel_helmet",
            Item::new,
            new Item.Properties()
                    .humanoidArmor(STEEL_ARMOR_MATERIAL, ArmorType.HELMET)
                    .durability(ArmorType.HELMET.getDurability(STEEL_ARMOR_BASE_DURABILITY))
    );

    public static final Item STEEL_CHESTPLATE = register(
            "steel_chestplate",
            Item::new,
            new Item.Properties()
                    .humanoidArmor(STEEL_ARMOR_MATERIAL, ArmorType.CHESTPLATE)
                    .durability(ArmorType.CHESTPLATE.getDurability(STEEL_ARMOR_BASE_DURABILITY))
    );

    public static final Item STEEL_LEGGINGS = register(
            "steel_leggings",
            Item::new,
            new Item.Properties()
                    .humanoidArmor(STEEL_ARMOR_MATERIAL, ArmorType.LEGGINGS)
                    .durability(ArmorType.LEGGINGS.getDurability(STEEL_ARMOR_BASE_DURABILITY))
    );

    public static final Item STEEL_BOOTS = register(
            "steel_boots",
            Item::new,
            new Item.Properties()
                    .humanoidArmor(STEEL_ARMOR_MATERIAL, ArmorType.BOOTS)
                    .durability(ArmorType.BOOTS.getDurability(STEEL_ARMOR_BASE_DURABILITY))
    );

    public static final int ALLOY_ARMOR_BASE_DURABILITY = 435;

    public static final ResourceKey<EquipmentAsset> ALLOY_ARMOR_MATERIAL_KEY = ResourceKey.create(EquipmentAssets.ROOT_ID, Identifier.fromNamespaceAndPath(PaterzItemz.MOD_ID, "alloy"));
    public static final TagKey<Item> REPAIRS_ALLOY_ARMOR = TagKey.create(BuiltInRegistries.ITEM.key(), Identifier.fromNamespaceAndPath(PaterzItemz.MOD_ID, "repairs_alloy_armor"));

    public static final ArmorMaterial ALLOY_ARMOR_MATERIAL = new ArmorMaterial(
            ALLOY_ARMOR_BASE_DURABILITY,
            Map.of(
                    ArmorType.HELMET, 3,
                    ArmorType.CHESTPLATE, 8,
                    ArmorType.LEGGINGS, 6,
                    ArmorType.BOOTS, 3
            ),
            5,
            SoundEvents.ARMOR_EQUIP_IRON,
            3.0F,
            0.1F,
            REPAIRS_ALLOY_ARMOR,
            ALLOY_ARMOR_MATERIAL_KEY
    );

    public static final Item ALLOY_HELMET = register(
            "alloy_helmet",
            Item::new,
            new Item.Properties()
                    .humanoidArmor(ALLOY_ARMOR_MATERIAL, ArmorType.HELMET)
                    .durability(ArmorType.HELMET.getDurability(ALLOY_ARMOR_BASE_DURABILITY))
    );

    public static final Item ALLOY_CHESTPLATE = register(
            "alloy_chestplate",
            Item::new,
            new Item.Properties()
                    .humanoidArmor(ALLOY_ARMOR_MATERIAL, ArmorType.CHESTPLATE)
                    .durability(ArmorType.CHESTPLATE.getDurability(ALLOY_ARMOR_BASE_DURABILITY))
    );

    public static final Item ALLOY_LEGGINGS = register(
            "alloy_leggings",
            Item::new,
            new Item.Properties()
                    .humanoidArmor(ALLOY_ARMOR_MATERIAL, ArmorType.LEGGINGS)
                    .durability(ArmorType.LEGGINGS.getDurability(ALLOY_ARMOR_BASE_DURABILITY))
    );

    public static final Item ALLOY_BOOTS = register(
            "alloy_boots",
            Item::new,
            new Item.Properties()
                    .humanoidArmor(ALLOY_ARMOR_MATERIAL, ArmorType.BOOTS)
                    .durability(ArmorType.BOOTS.getDurability(ALLOY_ARMOR_BASE_DURABILITY))
    );

    public static final int PIG_IRON_ARMOR_BASE_DURABILITY = 55;

    public static final ResourceKey<EquipmentAsset> PIG_IRON_ARMOR_MATERIAL_KEY = ResourceKey.create(EquipmentAssets.ROOT_ID, Identifier.fromNamespaceAndPath(PaterzItemz.MOD_ID, "pig_iron"));
    public static final TagKey<Item> REPAIRS_PIG_IRON_ARMOR = TagKey.create(BuiltInRegistries.ITEM.key(), Identifier.fromNamespaceAndPath(PaterzItemz.MOD_ID, "repairs_pig_iron_armor"));

    public static final ArmorMaterial PIG_IRON_ARMOR_MATERIAL = new ArmorMaterial(
            PIG_IRON_ARMOR_BASE_DURABILITY,
            Map.of(
                    ArmorType.HELMET, 3,
                    ArmorType.CHESTPLATE, 8,
                    ArmorType.LEGGINGS, 6,
                    ArmorType.BOOTS, 3
            ),
            5,
            SoundEvents.ARMOR_EQUIP_IRON,
            0.0F,
            0.0F,
            REPAIRS_PIG_IRON_ARMOR,
            PIG_IRON_ARMOR_MATERIAL_KEY
    );

    public static final Item PIG_IRON_HELMET = register(
            "pig_iron_helmet",
            Item::new,
            new Item.Properties()
                    .humanoidArmor(PIG_IRON_ARMOR_MATERIAL, ArmorType.HELMET)
                    .durability(ArmorType.HELMET.getDurability(PIG_IRON_ARMOR_BASE_DURABILITY))
    );

    public static final Item PIG_IRON_CHESTPLATE = register(
            "pig_iron_chestplate",
            Item::new,
            new Item.Properties()
                    .humanoidArmor(PIG_IRON_ARMOR_MATERIAL, ArmorType.CHESTPLATE)
                    .durability(ArmorType.CHESTPLATE.getDurability(PIG_IRON_ARMOR_BASE_DURABILITY))
    );

    public static final Item PIG_IRON_LEGGINGS = register(
            "pig_iron_leggings",
            Item::new,
            new Item.Properties()
                    .humanoidArmor(PIG_IRON_ARMOR_MATERIAL, ArmorType.LEGGINGS)
                    .durability(ArmorType.LEGGINGS.getDurability(PIG_IRON_ARMOR_BASE_DURABILITY))
    );

    public static final Item PIG_IRON_BOOTS = register(
            "pig_iron_boots",
            Item::new,
            new Item.Properties()
                    .humanoidArmor(PIG_IRON_ARMOR_MATERIAL, ArmorType.BOOTS)
                    .durability(ArmorType.BOOTS.getDurability(PIG_IRON_ARMOR_BASE_DURABILITY))
    );

    public static void initialize() {
        Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, CUSTOM_CREATIVE_TAB_KEY, CUSTOM_CREATIVE_TAB);
    }

    public static final ResourceKey<CreativeModeTab> CUSTOM_CREATIVE_TAB_KEY = ResourceKey.create(
            BuiltInRegistries.CREATIVE_MODE_TAB.key(), Identifier.fromNamespaceAndPath(PaterzItemz.MOD_ID, "creative_tab")
    );
    public static final CreativeModeTab CUSTOM_CREATIVE_TAB = FabricCreativeModeTab.builder()
            .icon(() -> new ItemStack(ModItems.RECURVED_BOW))
            .title(Component.translatable("PaterzItemz"))
            .displayItems((params, output) -> {
                output.accept(ModItems.BRONZE_INGOT);
                output.accept(ModItems.TIN_INGOT);
                output.accept(ModItems.STEEL_INGOT);
                output.accept(ModItems.ALLOY_INGOT);
                output.accept(ModItems.PIG_IRON_INGOT);

                output.accept(ModItems.RAW_SQUID_RING);
                output.accept(ModItems.COOKED_SQUID_RING);
                output.accept(ModItems.COOKED_TROPICAL_FISH);
                output.accept(ModItems.GRUEL);

                output.accept(ModItems.RAW_BRONZE);
                output.accept(ModItems.RAW_TIN);
                output.accept(ModItems.RAW_STEEL);
                output.accept(ModItems.RAW_ALLOY);
                output.accept(ModItems.RAW_PIG_IRON);

                output.accept(ModItems.BRONZE_UPGRADE_KIT);
                output.accept(ModItems.STEEL_UPGRADE_KIT);
                output.accept(ModItems.ALLOY_UPGRADE_KIT);
                output.accept(ModItems.MOLTEN_UPGRADE_KIT);
                output.accept(ModItems.PIG_IRON_UPGRADE_KIT);
                output.accept(ModItems.RECURVED_BOW_UPGRADE_KIT);

                output.accept(ModItems.OXIDIZED_COPPER_INGOT);

                output.accept(ModItems.BRONZE_SWORD);
                output.accept(ModItems.STEEL_SWORD);
                output.accept(ModItems.ALLOY_SWORD);
                output.accept(ModItems.PIG_IRON_SWORD);
                output.accept(ModItems.MOLTEN_SWORD);
                output.accept(ModItems.OLD_BLADE);
                output.accept(ModItems.BLOODFORGE_BLADE);
                output.accept(ModItems.BLOODFORGE_KATANA);
                output.accept(ModItems.STORMBRINGER);
                output.accept(ModItems.STORMSOUL);
                output.accept(ModItems.RECURVED_BOW);

                output.accept(ModItems.BRONZE_HELMET);
                output.accept(ModItems.BRONZE_CHESTPLATE);
                output.accept(ModItems.BRONZE_LEGGINGS);
                output.accept(ModItems.BRONZE_BOOTS);

                output.accept(ModItems.STEEL_HELMET);
                output.accept(ModItems.STEEL_CHESTPLATE);
                output.accept(ModItems.STEEL_LEGGINGS);
                output.accept(ModItems.STEEL_BOOTS);

                output.accept(ModItems.ALLOY_HELMET);
                output.accept(ModItems.ALLOY_CHESTPLATE);
                output.accept(ModItems.ALLOY_LEGGINGS);
                output.accept(ModItems.ALLOY_BOOTS);

                output.accept(ModItems.PIG_IRON_HELMET);
                output.accept(ModItems.PIG_IRON_CHESTPLATE);
                output.accept(ModItems.PIG_IRON_LEGGINGS);
                output.accept(ModItems.PIG_IRON_BOOTS);

                output.accept(ModItems.BRONZE_PICKAXE);
                output.accept(ModItems.STEEL_PICKAXE);
                output.accept(ModItems.ALLOY_PICKAXE);
                output.accept(ModItems.PIG_IRON_PICKAXE);

                output.accept(ModItems.BRONZE_AXE);
                output.accept(ModItems.STEEL_AXE);
                output.accept(ModItems.ALLOY_AXE);
                output.accept(ModItems.PIG_IRON_AXE);

                output.accept(ModItems.BRONZE_SHOVEL);
                output.accept(ModItems.STEEL_SHOVEL);
                output.accept(ModItems.ALLOY_SHOVEL);
                output.accept(ModItems.PIG_IRON_SHOVEL);

                output.accept(ModItems.BRONZE_HOE);
                output.accept(ModItems.STEEL_HOE);
                output.accept(ModItems.ALLOY_HOE);
                output.accept(ModItems.PIG_IRON_HOE);

                output.accept(ModBlocks.BRONZE_BLOCK.asItem());
                output.accept(ModBlocks.STEEL_BLOCK.asItem());
                output.accept(ModBlocks.TIN_BLOCK.asItem());
                output.accept(ModBlocks.TIN_ORE.asItem());
                output.accept(ModBlocks.ALLOY_BLOCK.asItem());
                output.accept(ModBlocks.PIG_IRON_BLOCK.asItem());
                output.accept(ModBlocks.DEEPSLATE_TIN_ORE.asItem());
                output.accept(ModBlocks.EFFICIENT_FURNACE.asItem());
            })
            .build();
}