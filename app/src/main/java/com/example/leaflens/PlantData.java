
package com.example.leaflens;

public class PlantData {

    public static String[] search(String name) {

        switch (name.toLowerCase().trim()) {

            case "rose":
                return new String[]{
                        "Rose",
                        "Rosa",
                        "Temperate",
                        "Roses have been cultivated for thousands of years."
                };

            case "sunflower":
                return new String[]{
                        "Sunflower",
                        "Helianthus annuus",
                        "Warm and sunny",
                        "Young sunflowers follow the movement of the sun."
                };

            case "orchid":
                return new String[]{
                        "Orchid",
                        "Orchidaceae",
                        "Varies by species",
                        "Some orchids grow on trees."
                };

            case "tulip":
                return new String[]{
                        "Tulip",
                        "Tulipa",
                        "Cool and temperate",
                        "Tulips grow from underground bulbs."
                };

            case "lavender":
                return new String[]{
                        "Lavender",
                        "Lavandula",
                        "Warm and dry",
                        "Lavender is known for its fragrant flowers."
                };

            case "aloe":
            case "aloe vera":
                return new String[]{
                        "Aloe Vera",
                        "Aloe vera",
                        "Warm and dry",
                        "Its thick leaves store water."
                };

            case "cactus":
                return new String[]{
                        "Cactus",
                        "Cactaceae",
                        "Generally dry",
                        "Most cactus spines are modified leaves."
                };

            case "daisy":
                return new String[]{
                        "Common Daisy",
                        "Bellis perennis",
                        "Temperate",
                        "Each flower head contains many tiny flowers."
                };

            case "lotus":
                return new String[]{
                        "Lotus",
                        "Nelumbo nucifera",
                        "Warm and aquatic",
                        "Lotus leaves naturally repel water."
                };

            case "jasmine":
                return new String[]{
                        "Jasmine",
                        "Jasminum",
                        "Warm and tropical",
                        "Many jasmine species produce fragrant flowers."
                };

            case "hibiscus":
                return new String[]{
                        "Hibiscus",
                        "Hibiscus",
                        "Tropical and subtropical",
                        "Some hibiscus species are used to make tea."
                };

            case "bamboo":
                return new String[]{
                        "Bamboo",
                        "Bambusoideae",
                        "Varies by species",
                        "Bamboo belongs to the grass family."
                };

            case "mint":
                return new String[]{
                        "Mint",
                        "Mentha",
                        "Temperate",
                        "Mint leaves contain aromatic oils."
                };

            case "basil":
                return new String[]{
                        "Basil",
                        "Ocimum basilicum",
                        "Warm and sunny",
                        "Basil is commonly used in cooking."
                };

            case "dandelion":
                return new String[]{
                        "Dandelion",
                        "Taraxacum officinale",
                        "Temperate",
                        "Its seeds are dispersed by the wind."
                };

            case "lily":
                return new String[]{
                        "Lily",
                        "Lilium",
                        "Temperate",
                        "Lilies grow from underground bulbs."
                };

            case "peony":
                return new String[]{
                        "Peony",
                        "Paeonia",
                        "Cool and temperate",
                        "Some peony plants can live for over 100 years."
                };

            case "marigold":
                return new String[]{
                        "Marigold",
                        "Tagetes",
                        "Warm and sunny",
                        "Marigolds are native to the Americas."
                };

            case "chrysanthemum":
                return new String[]{
                        "Chrysanthemum",
                        "Chrysanthemum",
                        "Temperate",
                        "Chrysanthemums are often associated with autumn."
                };

            case "hydrangea":
                return new String[]{
                        "Hydrangea",
                        "Hydrangea",
                        "Mild and humid",
                        "Soil acidity can influence the flower color of some hydrangeas."
                };

            case "daffodil":
                return new String[]{
                        "Daffodil",
                        "Narcissus",
                        "Cool and temperate",
                        "Daffodils are among the first flowers to bloom in spring."
                };

            case "poppy":
                return new String[]{
                        "Common Poppy",
                        "Papaver rhoeas",
                        "Temperate",
                        "Poppies can produce thousands of tiny seeds."
                };

            case "violet":
                return new String[]{
                        "Violet",
                        "Viola",
                        "Cool and temperate",
                        "Some violet flowers are edible."
                };

            case "magnolia":
                return new String[]{
                        "Magnolia",
                        "Magnolia",
                        "Temperate and subtropical",
                        "Magnolias evolved before bees appeared."
                };

            case "gardenia":
                return new String[]{
                        "Gardenia",
                        "Gardenia jasminoides",
                        "Warm and humid",
                        "Gardenias are known for their fragrant white flowers."
                };

            case "carnation":
                return new String[]{
                        "Carnation",
                        "Dianthus caryophyllus",
                        "Temperate",
                        "Carnations have been cultivated for centuries."
                };

            case "cherry blossom":
            case "cherry tree":
                return new String[]{
                        "Cherry Blossom",
                        "Prunus",
                        "Temperate",
                        "Cherry blossom viewing is a traditional celebration in Japan."
                };

            case "oak":
            case "oak tree":
                return new String[]{
                        "Oak Tree",
                        "Quercus",
                        "Generally temperate",
                        "Oak trees produce acorns."
                };

            case "maple":
            case "maple tree":
                return new String[]{
                        "Maple Tree",
                        "Acer",
                        "Generally temperate",
                        "Sugar maple sap is used to produce maple syrup."
                };

            case "pine":
            case "pine tree":
                return new String[]{
                        "Pine Tree",
                        "Pinus",
                        "Varies by species",
                        "Pine trees produce seeds inside cones."
                };

            case "palm":
            case "palm tree":
                return new String[]{
                        "Palm Tree",
                        "Arecaceae",
                        "Tropical and subtropical",
                        "Coconuts and dates grow on different types of palms."
                };

            case "willow":
            case "willow tree":
                return new String[]{
                        "Willow Tree",
                        "Salix",
                        "Temperate and moist",
                        "Willows often grow near rivers and lakes."
                };

            case "eucalyptus":
                return new String[]{
                        "Eucalyptus",
                        "Eucalyptus",
                        "Generally warm",
                        "Eucalyptus leaves are a major food source for koalas."
                };

            case "olive":
            case "olive tree":
                return new String[]{
                        "Olive Tree",
                        "Olea europaea",
                        "Mediterranean",
                        "Olive trees can live for hundreds of years."
                };

            case "apple":
            case "apple tree":
                return new String[]{
                        "Apple Tree",
                        "Malus domestica",
                        "Temperate",
                        "There are thousands of cultivated apple varieties."
                };

            case "rosemary":
                return new String[]{
                        "Rosemary",
                        "Salvia rosmarinus",
                        "Warm and dry",
                        "Rosemary is an evergreen aromatic herb."
                };

            case "thyme":
                return new String[]{
                        "Thyme",
                        "Thymus vulgaris",
                        "Warm and dry",
                        "Thyme has been used in cooking for centuries."
                };

            case "sage":
                return new String[]{
                        "Sage",
                        "Salvia officinalis",
                        "Mediterranean",
                        "Sage has soft, aromatic gray-green leaves."
                };

            case "parsley":
                return new String[]{
                        "Parsley",
                        "Petroselinum crispum",
                        "Temperate",
                        "Parsley is naturally a biennial plant."
                };

            case "cilantro":
            case "coriander":
                return new String[]{
                        "Cilantro",
                        "Coriandrum sativum",
                        "Cool and temperate",
                        "Cilantro leaves and coriander seeds come from the same plant."
                };

            case "monstera":
            case "swiss cheese plant":
                return new String[]{
                        "Monstera",
                        "Monstera deliciosa",
                        "Tropical and humid",
                        "Mature monstera leaves develop natural holes and splits."
                };

            case "snake plant":
                return new String[]{
                        "Snake Plant",
                        "Dracaena trifasciata",
                        "Warm and relatively dry",
                        "Snake plants can tolerate long periods without watering."
                };

            case "peace lily":
                return new String[]{
                        "Peace Lily",
                        "Spathiphyllum",
                        "Tropical and humid",
                        "Its white flower-like structure is actually a modified leaf."
                };

            case "jade plant":
                return new String[]{
                        "Jade Plant",
                        "Crassula ovata",
                        "Warm and dry",
                        "Jade plants store water in their thick leaves."
                };

            case "venus flytrap":
            case "venus fly trap":
                return new String[]{
                        "Venus Flytrap",
                        "Dionaea muscipula",
                        "Humid and temperate",
                        "Venus flytraps capture insects using sensitive trigger hairs."
                };


                default:
                return null;
        }
    }
}
