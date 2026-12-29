package mainProjects.project01.MobileStoreManagement;

public class MobileStore {
    //  Taking the store capacity.
    private final Mobile[] mobiles = new Mobile[10];

    //    Taking stock
    private void takeStock(int mobileId, String brand, String model, int price, byte ram) {
        int mobileIndexLocation = -1;
        for (int i = 0; i < mobiles.length; i++) {
            if (mobiles[i] == null) {
                mobileIndexLocation = i;
                break;
            }
        }
//        checking the store has space to take stock
        if (mobileIndexLocation == -1) {
            throw new IllegalStateException("The store is at full capacity, Stock rejected!");
        }
        mobiles[mobileIndexLocation] = new Mobile(mobileId, brand, model, price, ram);
    }

    //    Taking stock without assigning the price details
    private void takeStock(int mobileId, String brand, String model, byte ram) {
        int mobileIndexLocation = -1;
        for (int i = 0; i < mobiles.length; i++) {
            if (mobiles[i] == null) {
                mobileIndexLocation = i;
                break;
            }
        }
//        checking the store has space to take stock
        if (mobileIndexLocation == -1) {
            throw new IllegalStateException("The store is at full capacity, Stock rejected!");
        }
        mobiles[mobileIndexLocation] = new Mobile(mobileId, brand, model, ram);

//        allocating/setting the price for the un-set mobile.
        mobiles[mobileIndexLocation].setPrice(settingPrice(brand, model, ram));
    }

    //    Allocation the price to un-set price mobiles.
    private int settingPrice(String brand, String model, byte ram) {
        switch (brand) {

            case "Apple":
                switch (model) {
                    case "iPhone 16":
//                        this is switch expression applied to 'ram', below following brand are following the switch expression from 'brand'.
                        return switch (ram) {
                            case 8 -> 69_900;
                            case 12 -> 79_900;
                            default -> ram < 8 ? 55_900 : 89_900;
                        };

                    case "iPhone 16 Pro":
                        return switch (ram) {
                            case 8 -> 75_900;
                            case 12 -> 89_900;
                            default -> ram < 8 ? 59_900 : 99_900;
                        };

                    case "iPhone 16 Pro Max":
                        return switch (ram) {
                            case 8 -> 89_900;
                            case 12 -> 99_900;
                            default -> ram < 8 ? 69_900 : 1_09_900;
                        };

                    case "iPhone 17":
                        return switch (ram) {
                            case 8 -> 79_900;
                            case 12 -> 89_900;
                            default -> ram < 8 ? 69_900 : 99_900;
                        };

                    case "iPhone 17 Pro":
                        return switch (ram) {
                            case 8 -> 1_09_900;
                            case 12 -> 1_19_900;
                            default -> ram < 8 ? 99_900 : 1_29_900;
                        };

                    case "iPhone 17 Pro Max":
                        return switch (ram) {
                            case 8 -> 1_19_900;
                            case 12 -> 1_29_900;
                            default -> ram < 8 ? 1_09_900 : 1_39_900;
                        };

                    case "iPhone 18":
                        return switch (ram) {
                            case 8 -> 89_900;
                            case 12 -> 99_900;
                            default -> ram < 8 ? 79_900 : 1_09_900;
                        };

                    case "iPhone 18 Pro":
                        return switch (ram) {
                            case 8 -> 1_19_900;
                            case 12 -> 1_29_900;
                            default -> ram < 8 ? 1_09_900 : 1_39_900;
                        };

                    case "iPhone 18 Pro Max":
                        return switch (ram) {
                            case 8 -> 1_29_900;
                            case 12 -> 1_39_900;
                            default -> ram < 8 ? 1_19_900 : 1_49_900;
                        };

                    default:
                        return 5_000;
                }

            case "Samsung":
//                This is switch expression applied directly to 'model'.
                return switch (model) {
                    case "Galaxy S24" -> switch (ram) {
                        case 8 -> 59_999;
                        case 12 -> 69_999;
                        default -> 49_999;
                    };
                    case "Galaxy S24 Ultra" -> switch (ram) {
                        case 8 -> 1_09_999;
                        case 12 -> 1_29_999;
                        default -> 99_999;
                    };
                    case "Galaxy S25" -> switch (ram) {
                        case 8 -> 79_999;
                        case 12 -> 89_999;
                        default -> 69_999;
                    };
                    case "Galaxy S25 Ultra" -> switch (ram) {
                        case 8 -> 1_19_999;
                        case 12 -> 1_39_999;
                        default -> 1_09_999;
                    };
                    case "Galaxy A56" -> switch (ram) {
                        case 8 -> 32_999;
                        case 12 -> 38_999;
                        default -> 29_999;
                    };
                    default -> 5_000;
                };

            case "Google":
                return switch (model) {
                    case "Pixel 9" -> switch (ram) {
                        case 8 -> 69_999;
                        case 12 -> 79_999;
                        default -> 59_999;
                    };
                    case "Pixel 9 Pro" -> switch (ram) {
                        case 8 -> 89_999;
                        case 12 -> 99_999;
                        default -> 79_999;
                    };
                    case "Pixel 9 Pro XL" -> switch (ram) {
                        case 8 -> 99_999;
                        case 12 -> 1_09_999;
                        default -> 89_999;
                    };
                    case "Pixel 10" -> switch (ram) {
                        case 8 -> 79_999;
                        case 12 -> 89_999;
                        default -> 69_999;
                    };
                    case "Pixel 10 Pro" -> switch (ram) {
                        case 8 -> 1_09_999;
                        case 12 -> 1_19_999;
                        default -> 99_999;
                    };
                    default -> 5_000;
                };

            case "Oneplus":
                return switch (model) {
                    case "OnePlus 12" -> switch (ram) {
                        case 8 -> 59_999;
                        case 12 -> 69_999;
                        default -> 49_999;
                    };
                    case "OnePlus 12R" -> switch (ram) {
                        case 8 -> 39_999;
                        case 12 -> 45_999;
                        default -> 34_999;
                    };
                    case "OnePlus 13" -> switch (ram) {
                        case 8 -> 69_999;
                        case 12 -> 79_999;
                        default -> 59_999;
                    };
                    case "OnePlus 13R" -> switch (ram) {
                        case 8 -> 42_999;
                        case 12 -> 49_999;
                        default -> 37_999;
                    };
                    default -> 5_000;
                };

            case "vivo":
                return switch (model) {
                    case "Vivo X100" -> switch (ram) {
                        case 8 -> 59_999;
                        case 12 -> 69_999;
                        default -> 49_999;
                    };
                    case "Vivo X100 Pro" -> switch (ram) {
                        case 8 -> 79_999;
                        case 12 -> 89_999;
                        default -> 69_999;
                    };
                    case "Vivo V40" -> switch (ram) {
                        case 8 -> 34_999;
                        case 12 -> 39_999;
                        default -> 29_999;
                    };
                    case "Vivo V50" -> switch (ram) {
                        case 8 -> 36_999;
                        case 12 -> 42_999;
                        default -> 31_999;
                    };
                    default -> 5_000;
                };

            default:
                System.out.println("This mobile has no recognized brand!");
                return 5_000;
        }
    }

    //    Display all mobile's
    private void displayAllMobiles() {
        System.out.println("Store: " + Mobile.getStoreName());
        for (Mobile mobile : mobiles) {
            if (mobile != null) {
                mobile.showDetails();
            }
        }
        System.out.println("Total stock: " + Mobile.getTotalMobiles());
    }

    //    Search mobile using mobile ID
    private Mobile searchMobileByID(int mobileId) {
        for (Mobile mobile : mobiles) {
            if (mobile != null && mobile.getMobileId() == mobileId) {
                return mobile;
            }
        }
        System.out.println("The mobile is not found!");
        return null;
    }
}
