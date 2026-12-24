package velrondevs.botania.client.integration.ponder;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class PonderStringsFunctional {
	public static final String PREFIX = "functional_flower_";

	private static final Map<String, List<String>> ENGLISH = new LinkedHashMap<>();

	@FunctionalInterface
	public interface LangConsumer {
		void accept(String key, String english);
	}

	private PonderStringsFunctional() {}

	static String sceneId(String flower) {
		return PREFIX + flower;
	}

	private static void add(String flower, String[] english) {
		ENGLISH.put(sceneId(flower), List.of(english));
	}

	static void register(Map<String, List<String>> scenes) {
		scenes.putAll(ENGLISH);
	}

	public static void lang(LangConsumer consumer) {
		Map<String, String> sorted = new TreeMap<>();
		for (Map.Entry<String, List<String>> entry : ENGLISH.entrySet()) {
			List<String> english = entry.getValue();
			String base = "botania.ponder." + entry.getKey();
			sorted.put(base + ".header", english.getFirst());
			for (int i = 1; i < english.size(); i++) {
				sorted.put(base + ".text_" + i, english.get(i));
			}
		}
		sorted.forEach(consumer::accept);
	}

	static {
		add("agricarnation", new String[] {
				"Growing Plants with the Agricarnation",
				"The Agricarnation makes plants around it grow faster: crops, saplings, sugar cane, cacti and many more",
				"Like most functional flowers it runs on Mana from a Mana Pool. It binds by itself to the nearest Pool within 10 blocks, or you can bind it with the Wand of the Forest: click the flower, then the Pool",
				"Every 6 ticks it picks a random spot in its area and gives the plant there an extra growth tick. Each boost costs 5 Mana",
				"It covers an 11x11 area, from 1 block below to 4 blocks above the flower. The Agricarnation Petite only covers 5x5",
				"Azaleas get a bone meal attempt instead. Grass, mushrooms and mangrove leaves are ignored. A Redstone signal turns the flower off"
		});
		add("bellethorn", new String[] {
				"Hurting Mobs with the Bellethorne",
				"The Bellethorne hurts every creature near it except players. Use it to kill the mobs that end up in a farm",
				"It takes its Mana from a Mana Pool within 10 blocks. Each hit deals 4 damage and costs 24 Mana",
				"Every 5 ticks it strikes each mob in range that is not still flashing red from the last hit. Witches take 20 damage",
				"Its range is 6 blocks in every direction, a 13x13x13 cube. The Bellethorne Petite only reaches 1 block",
				"Careful: animals, villagers and pets get hurt too. Only players are safe. A Redstone signal turns the flower off"
		});
		add("bergamute", new String[] {
				"Muffling Sounds with the Bergamute",
				"The Bergamute muffles sounds around it. It does not need any Mana",
				"Sounds made within 4 blocks of a Bergamute play at half volume. Every extra Bergamute nearby halves them again, up to 8 flowers",
				"It also blocks vibrations: a Sculk Sensor does not notice vibrations that travel through the Bergamute's range",
				"Horns do not harvest blocks in its range, and the Drum of the Gathering skips the mobs inside it. A Redstone signal turns the flower off"
		});
		add("bubbell", new String[] {
				"Air Bubbles with the Bubbell",
				"The Bubbell pushes water away, making an air bubble you can walk and breathe in",
				"It draws Mana from a Mana Pool within 10 blocks and burns 4 Mana every tick while active, so it needs a steady supply",
				"The bubble starts small and grows by one block every half second, up to a radius of 12 blocks. The Bubbell Petite stops at 6",
				"The water is not destroyed, only replaced by special air. When the flower runs out of Mana or is broken, the water flows back"
		});
		add("clayconia", new String[] {
				"Making Clay with the Clayconia",
				"The Clayconia turns Sand into Clay Balls",
				"It draws Mana from a Mana Pool within 10 blocks. Every Sand block it converts costs 80 Mana",
				"Every quarter of a second it removes a random Sand block in its area and drops a Clay Ball where it was. Red Sand works too",
				"Its area is 11x11 blocks and reaches 3 blocks up and down. The Clayconia Petite covers 5x5, 1 block up and down"
		});
		add("daffomill", new String[] {
				"Blowing Items with the Daffomill",
				"The Daffomill blows dropped items away in the direction it faces",
				"It draws Mana from a Mana Pool within 10 blocks, but barely uses any: 1 Mana keeps it blowing for a whole second",
				"Items in a strip 5 blocks wide and 16 blocks long in front of it are pushed along. It reaches 3 blocks up and down too",
				"It faces the way you were looking when you placed it. Sneak and right-click it with the Wand of the Forest to turn it clockwise",
				"A Redstone signal stops the wind. Use it to carry drops to a Hopperhock or a collection point"
		});
		add("dreadthorn", new String[] {
				"Culling Animals with the Dreadthorne",
				"The Dreadthorne is a Bellethorne that only attacks adult animals. Babies, monsters and players are left alone",
				"It draws Mana from a Mana Pool within 10 blocks. Each hit deals 4 damage and costs 30 Mana",
				"Put it in an animal pen: the adults are killed for their drops while the babies grow up safely",
				"It reaches 6 blocks in every direction and strikes every 5 ticks. A Redstone signal turns it off, for example while you breed the animals"
		});
		add("exoflame", new String[] {
				"Heating Furnaces with the Exoflame",
				"The Exoflame heats the furnaces around it, so they smelt without any fuel",
				"It draws Mana from a Mana Pool within 10 blocks. Whenever a furnace runs out of heat, it adds 10 seconds of burning for 300 Mana",
				"It also makes them cook 50% faster. Furnaces, Smokers and Blast Furnaces all work",
				"Its area is 11x11 blocks, 2 blocks up and down. It only heats furnaces that have something to smelt"
		});
		add("fallen_kanade", new String[] {
				"Healing with the Fallen Kanade",
				"The Fallen Kanade heals players and tamed animals standing near it",
				"It draws Mana from a Mana Pool within 10 blocks. Every heal costs 120 Mana",
				"Anyone in range without Regeneration gets Regeneration III for 3 seconds, renewed as soon as it ends",
				"Its range is only 2 blocks, a 5x5x5 area. It works on players, tamed wolves, cats and parrots, and tamed horses. Wild animals and monsters are ignored"
		});
		add("heisei_dream", new String[] {
				"Turning Monsters against Each Other",
				"The Heisei Dream makes monsters fight each other",
				"It draws Mana from a Mana Pool within 10 blocks. Turning one monster against another costs 100 Mana",
				"When at least two monsters are within 5 blocks, it picks one that is not already fighting a monster and makes it attack another one",
				"Its area is 11x11x11 blocks. It only affects hostile mobs and cannot be turned off with Redstone"
		});
		add("hopperhock", new String[] {
				"Collecting Items with the Hopperhock",
				"The Hopperhock picks up items lying around it and puts them into an inventory next to it",
				"Place a chest or any other inventory touching the flower on any side. Items within 6 blocks are moved into it",
				"It works without Mana, but with Mana from a nearby Mana Pool its range grows to 10 blocks. It only spends 1 Mana on the ticks when it moves items",
				"An Item Frame on an inventory works as a filter. Sneak and right-click the flower with the Wand of the Forest to switch between accepting only the framed items, rejecting them, or ignoring the frames",
				"The Hopperhock Petite reaches 1 block, or 2 with Mana. A Redstone signal turns either version off"
		});
		add("hyacidus", new String[] {
				"Poisoning Mobs with the Hyacidus",
				"The Hyacidus poisons the creatures around it. Players are never affected",
				"It draws Mana from a Mana Pool within 10 blocks. Every mob it poisons costs 20 Mana",
				"Mobs in range get Poison for 3 seconds, renewed as soon as it wears off. Poison never kills: it stops at half a heart",
				"Its range is 6 blocks in every direction. Undead mobs and spiders are immune to poison. A Redstone signal turns the flower off"
		});
		add("jaded_amaranthus", new String[] {
				"Planting Flowers with the Jaded Amaranthus",
				"The Jaded Amaranthus plants Mystical Flowers around it",
				"It draws Mana from a Mana Pool within 10 blocks. Every flower costs 100 Mana",
				"Every 1.5 seconds it picks a random spot within 4 blocks and plants a flower of a random colour on the highest block there",
				"It covers a 9x9 area. The flowers need ground they can grow on, like grass or dirt. A Redstone signal turns it off"
		});
		add("jiyuulia", new String[] {
				"Pushing Mobs away with the Jiyuulia",
				"The Jiyuulia pushes mobs away, keeping an area clear",
				"It draws Mana from a Mana Pool within 10 blocks and burns 1 Mana every 4 ticks while it has any, about 5 per second",
				"Every mob within 8 blocks is pushed away from the flower, twice as hard as a Tangleberrie pulls",
				"Players and bosses are not affected. The Jiyuulia Petite only reaches 3 blocks"
		});
		add("labellia", new String[] {
				"Naming with the Labellia",
				"The Labellia names mobs and items using Name Tags",
				"Rename a Name Tag in an Anvil and throw it right onto the flower",
				"Every mob and every dropped item within 2 blocks, at the flower's height, gets that name, and the Name Tag is used up. Named mobs never despawn",
				"It draws Mana from a Mana Pool within 10 blocks. Each Name Tag costs 500 Mana. A Redstone signal turns it off"
		});
		add("loonium", new String[] {
				"Summoning Loot with the Loonium",
				"The Loonium conjures treasure from dungeon loot",
				"It needs a lot of Mana: 35000 for each use. Bind it to a Mana Pool within 10 blocks that is kept well filled",
				"By default it works every 10 seconds and drops one random item from dungeon loot within 3 blocks of it. Cost, interval, amount and radius can be changed in the config",
				"Placed inside a structure, like a Stronghold or a Desert Pyramid, it uses that structure's loot instead",
				"The config can switch it to MOBS mode. Then every 5 seconds it summons a monster within 5 blocks that carries the loot and drops it when killed",
				"Those monsters get Regeneration, Fire Resistance, Resistance and Strength. Nothing spawns on Peaceful or while 10 mobs are within 9 blocks. A Redstone signal turns the flower off"
		});
		add("manastar", new String[] {
				"Watching Mana with the Manastar",
				"The Manastar shows whether the Mana Pools next to it are filling up or draining. It does not use any Mana",
				"Place it right beside one or more Mana Pools. Only Pools touching its four sides count",
				"While the Pools gain Mana, it gives off blue sparks",
				"While they lose Mana the sparks turn red. It compares the total every 3 seconds"
		});
		add("marimorphosis", new String[] {
				"Metamorphic Stone with the Marimorphosis",
				"The Marimorphosis turns Stone into Metamorphic Stone",
				"It draws Mana from a Mana Pool within 10 blocks. With the default settings each block costs 25 Mana",
				"Every half second it converts a random Stone block in its area. The kind of stone depends on the biome: a forest mostly gives Forest Stone, a desert Desert Stone",
				"Its area is 9x9 blocks, 2 blocks up and down. The Marimorphosis Petite covers 5x5, 1 block up and down. Cost, speed and area can be changed in the config, and a Redstone signal turns it off"
		});
		add("medumone", new String[] {
				"Freezing Mobs with the Medumone",
				"The Medumone freezes the creatures around it in place. Players can still move freely",
				"Without Mana it does nothing. It draws Mana from a Mana Pool within 10 blocks and spends 1 Mana every tick for each mob it holds, so keep the Pool well supplied",
				"Every mob within 6 blocks gets an extreme Slowness that stops it completely, as long as the flower has Mana",
				"A Redstone signal turns it off, and the mobs can walk again"
		});
		add("orechid", new String[] {
				"Making Ores with the Orechid",
				"The Orechid turns Stone into ores",
				"It draws Mana from a Mana Pool within 10 blocks. With the default settings every ore costs 100 Mana",
				"Every 5 seconds it picks a random Stone block in its area and turns it into a random ore. Common ores like Coal and Iron appear most often",
				"Deepslate turns into the deepslate versions of the ores. Its area is 7x7 blocks, 1 block up and down",
				"Cost and area can be changed in the config. In Garden of Glass it works much faster. A Redstone signal turns it off"
		});
		add("orechid_ignem", new String[] {
				"Nether Ores with the Orechid Ignem",
				"The Orechid Ignem turns Netherrack into Nether ores",
				"It draws Mana from a Mana Pool within 10 blocks. With the default settings every ore costs 120 Mana",
				"Every 5 seconds it turns a random Netherrack block in its area into Nether Quartz Ore, Nether Gold Ore or, rarely, Ancient Debris",
				"Its area is 7x7 blocks, 1 block up and down. By default it works in any dimension, but the config can limit it to dimensions with a ceiling, like the Nether. A Redstone signal turns it off"
		});
		add("pollidisiac", new String[] {
				"Breeding Animals with the Pollidisiac",
				"The Pollidisiac feeds animals with the food dropped near it",
				"It draws Mana from a Mana Pool within 10 blocks. Each feeding costs 12 Mana",
				"Drop the food an animal likes, like Wheat for Cows, within 6 blocks. Adults that can breed fall in love and pair up to make babies",
				"Sneak and right-click it with the Wand of the Forest to choose who gets fed: adults only, babies only, or both. Fed babies grow up faster",
				"It can also feed small flowers to Brown Mooshrooms, which then give Suspicious Stew"
		});
		add("rannuncarpus", new String[] {
				"Placing Blocks with the Rannuncarpus",
				"The Rannuncarpus picks up dropped blocks and places them in the world for you",
				"It looks at the block two below it, under the block it is planted on, and only places on top of blocks of that same type. Here that is Sandstone",
				"Every half second it takes a block item within 2 blocks of it and places it on a free matching spot up to 6 blocks away and 6 up or down",
				"Mana is optional: with Mana from a nearby Mana Pool the range grows to 8 blocks, for 1 Mana per block placed. The Rannuncarpus Petite places within 2 blocks, or 3 with Mana",
				"Sneak and right-click it with the Wand of the Forest to also match the exact block state. An Item Frame on the block below acts as an item filter. A Redstone signal turns it off"
		});
		add("solegnolia", new String[] {
				"Blocking Magnets with the Solegnolia",
				"The Solegnolia stops magnets from working near it. It does not need any Mana",
				"Items within 5 blocks of it cannot be pulled by a Ring of Magnetization or other magnets",
				"A player standing inside its range does not attract items either. Place it next to farms and machines that must keep their items",
				"The Solegnolia Petite only protects 1 block around it. A Redstone signal turns either version off"
		});
		add("spectranthemum", new String[] {
				"Teleporting Items with the Spectranthemum",
				"The Spectranthemum teleports items dropped near it to another place",
				"Bind it with the Wand of the Forest: right-click the flower, then the block the items should go to. Sneak while holding the wand to see the target",
				"Items within 2 blocks of the flower appear on top of the target block",
				"It draws Mana from a Mana Pool within 10 blocks. Each teleport costs 2 Mana per item for every block of distance: 64 items sent 10 blocks cost 1280 Mana. It holds up to 5000",
				"Items that store Mana, like Mana Tablets, are never teleported. A Redstone signal turns it off"
		});
		add("tangleberrie", new String[] {
				"Holding Mobs with the Tangleberrie",
				"The Tangleberrie keeps mobs from wandering away",
				"It draws Mana from a Mana Pool within 10 blocks and burns 1 Mana every 4 ticks while it has any, about 5 per second",
				"Any mob that gets between 6 and 7 blocks away is pulled back toward the flower, so it stays inside a circle of 6 blocks",
				"Players and bosses are not affected. The Tangleberrie Petite keeps mobs within 2 blocks, catching them up to 3 blocks away"
		});
		add("tigerseye", new String[] {
				"Taming Creepers with the Tigerseye",
				"The Tigerseye stops Creepers from exploding",
				"A Creeper within 10 blocks horizontally and 4 vertically has its fuse reset every tick, so it can never explode near the flower. This works even without Mana",
				"With Mana from a nearby Mana Pool it also pacifies each Creeper for good, for 70 Mana: the Creeper stops hunting players and runs away from them, even after leaving the area",
				"Its area is 21x21 blocks and 9 blocks tall, enough to protect a whole base"
		});
		add("vinculotus", new String[] {
				"Catching Endermen with the Vinculotus",
				"The Vinculotus catches teleporting Endermen",
				"It draws Mana from a Mana Pool within 10 blocks. Each captured teleport costs 50 Mana, and it only works while it holds more than 50",
				"When an Enderman teleports to a spot within 64 blocks of the flower, it lands right next to the flower instead",
				"With several Vinculotus around, a random one is chosen. Perfect for Enderman farms. A Redstone signal turns it off"
		});
	}
}
