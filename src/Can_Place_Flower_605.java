public class Can_Place_Flower_605 {
    public static boolean canPlaceFlowers(int[] flowerbed, int n) {

        for(int i = 0; i < flowerbed.length; i++) {
            if(flowerbed[i] == 0 && (i - 1 < 0 || flowerbed[i - 1] == 0) && (i + 1 >= flowerbed.length || flowerbed[i + 1] == 0)) {
                flowerbed[i] = 1;
                n--;

                if(n <= 0) return true;
            }
        }

        return n <= 0;
    }
}
