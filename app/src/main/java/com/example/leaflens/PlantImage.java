
package com.example.leaflens;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Path;

import java.util.Locale;

public class PlantImage {

    public static Bitmap generate(String name) {

        Bitmap bitmap = Bitmap.createBitmap(
                500, 400, Bitmap.Config.ARGB_8888);

        Canvas canvas = new Canvas(bitmap);
        Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG);

        canvas.drawColor(Color.rgb(234, 243, 232));

        switch (name.toLowerCase(Locale.ROOT)) {

            // Flowering plants
            case "rose":
                flower(canvas, paint, "#D94F70", 9, 25);
                break;

            case "sunflower":
                flower(canvas, paint, "#F5C542", 16, 43);
                break;

            case "orchid":
                flower(canvas, paint, "#B66AC4", 5, 15);
                break;

            case "tulip":
                tulip(canvas, paint, "#E87591");
                break;

            case "lavender":
                herb(canvas, paint, "#967BB6");
                break;

            case "common daisy":
                flower(canvas, paint, "#FFFFFF", 12, 25);
                break;

            case "lotus":
                flower(canvas, paint, "#ECA6C3", 10, 20);
                break;

            case "jasmine":
                flower(canvas, paint, "#FFFFFF", 5, 12);
                break;

            case "hibiscus":
                flower(canvas, paint, "#E84C55", 5, 18);
                break;

            case "dandelion":
                flower(canvas, paint, "#F5D547", 20, 15);
                break;

            case "lily":
                flower(canvas, paint, "#F8D6B3", 6, 12);
                break;

            case "peony":
                flower(canvas, paint, "#EBA5BB", 12, 20);
                break;

            case "marigold":
                flower(canvas, paint, "#F29B30", 14, 25);
                break;

            case "chrysanthemum":
                flower(canvas, paint, "#E4B9DD", 18, 18);
                break;

            case "hydrangea":
                flower(canvas, paint, "#8DA9D9", 12, 22);
                break;

            case "daffodil":
                flower(canvas, paint, "#F5DD55", 6, 30);
                break;

            case "common poppy":
                flower(canvas, paint, "#E44848", 4, 25);
                break;

            case "violet":
                flower(canvas, paint, "#8661B8", 5, 12);
                break;

            case "magnolia":
                flower(canvas, paint, "#F5DCE7", 8, 15);
                break;

            case "gardenia":
                flower(canvas, paint, "#FFFDF2", 7, 15);
                break;

            case "carnation":
                flower(canvas, paint, "#D96B98", 14, 15);
                break;

            // Trees
            case "cherry blossom":
                tree(canvas, paint, "#E8A9C2");
                break;

            case "oak tree":
                tree(canvas, paint, "#548348");
                break;

            case "maple tree":
                tree(canvas, paint, "#C87836");
                break;

            case "pine tree":
                pine(canvas, paint);
                break;

            case "palm tree":
                palm(canvas, paint);
                break;

            case "willow tree":
                tree(canvas, paint, "#8FAF61");
                break;

            case "eucalyptus":
                tree(canvas, paint, "#83A99A");
                break;

            case "olive tree":
                tree(canvas, paint, "#87965B");
                break;

            case "apple tree":
                tree(canvas, paint, "#63954D");

                paint.setColor(Color.RED);
                canvas.drawCircle(200, 130, 12, paint);
                canvas.drawCircle(290, 165, 12, paint);
                canvas.drawCircle(250, 95, 12, paint);
                break;

            // Herbs
            case "mint":
                herb(canvas, paint, "#4B9B63");
                break;

            case "basil":
                herb(canvas, paint, "#367D42");
                break;

            case "rosemary":
                herb(canvas, paint, "#527D68");
                break;

            case "thyme":
                herb(canvas, paint, "#7B9C61");
                break;

            case "sage":
                herb(canvas, paint, "#A1B29A");
                break;

            case "parsley":
                herb(canvas, paint, "#418F45");
                break;

            case "cilantro":
                herb(canvas, paint, "#70A34F");
                break;

            // Houseplants and other plants
            case "aloe vera":
                leaves(canvas, paint, "#619A70");
                break;

            case "cactus":
                cactus(canvas, paint);
                break;

            case "bamboo":
                bamboo(canvas, paint);
                break;

            case "monstera":
                herb(canvas, paint, "#326D46");
                break;

            case "snake plant":
                leaves(canvas, paint, "#416F48");
                break;

            case "peace lily":
                flower(canvas, paint, "#FFFFFF", 1, 12);
                break;

            case "jade plant":
                herb(canvas, paint, "#598D59");
                break;

            case "venus flytrap":
                flower(canvas, paint, "#83A94F", 2, 25);
                break;

            default:
                herb(canvas, paint, "#63965B");
        }

        return bitmap;
    }

    // Draw a flower
    private static void flower(Canvas c, Paint p,
                               String color, int petals, int center) {

        p.setColor(Color.rgb(66, 117, 74));
        p.setStrokeWidth(10);

        c.drawLine(250, 150, 250, 360, p);

        c.drawOval(155, 245, 250, 290, p);
        c.drawOval(250, 210, 345, 255, p);

        p.setColor(Color.parseColor(color));

        for (int i = 0; i < petals; i++) {
            c.save();
            c.rotate(i * 360f / petals, 250, 140);
            c.drawOval(220, 40, 280, 140, p);
            c.restore();
        }

        p.setColor(Color.rgb(194, 145, 55));
        c.drawCircle(250, 140, center, p);
    }

    // Draw a tulip
    private static void tulip(Canvas c, Paint p, String color) {

        p.setColor(Color.rgb(66, 117, 74));
        p.setStrokeWidth(10);
        c.drawLine(250, 150, 250, 360, p);

        c.drawOval(150, 230, 250, 285, p);
        c.drawOval(250, 200, 350, 255, p);

        p.setColor(Color.parseColor(color));
        c.drawOval(175, 70, 325, 210, p);

        c.drawOval(175, 45, 245, 165, p);
        c.drawOval(255, 45, 325, 165, p);
    }

    // Draw a tree
    private static void tree(Canvas c, Paint p, String color) {

        p.setColor(Color.rgb(125, 88, 58));
        c.drawRect(230, 180, 270, 360, p);

        p.setColor(Color.parseColor(color));
        c.drawCircle(250, 110, 85, p);
        c.drawCircle(180, 170, 70, p);
        c.drawCircle(320, 170, 70, p);
        c.drawCircle(250, 200, 75, p);
    }

    // Draw a pine tree
    private static void pine(Canvas c, Paint p) {

        p.setColor(Color.rgb(125, 88, 58));
        c.drawRect(230, 280, 270, 360, p);

        p.setColor(Color.rgb(47, 104, 66));

        for (int i = 0; i < 3; i++) {
            Path triangle = new Path();
            triangle.moveTo(250, 30 + i * 70);
            triangle.lineTo(150 - i * 25, 180 + i * 70);
            triangle.lineTo(350 + i * 25, 180 + i * 70);
            triangle.close();
            c.drawPath(triangle, p);
        }
    }

    // Draw a palm tree
    private static void palm(Canvas c, Paint p) {

        p.setColor(Color.rgb(150, 108, 65));
        p.setStrokeWidth(25);
        c.drawLine(220, 360, 250, 110, p);

        p.setColor(Color.rgb(66, 135, 72));

        for (int i = 0; i < 7; i++) {
            c.save();
            c.rotate(i * 45f, 250, 110);
            c.drawOval(240, 85, 395, 125, p);
            c.restore();
        }
    }

    // Draw herbs and leafy plants
    private static void herb(Canvas c, Paint p, String color) {

        p.setColor(Color.rgb(66, 117, 74));
        p.setStrokeWidth(8);
        c.drawLine(250, 70, 250, 320, p);

        p.setColor(Color.parseColor(color));

        for (int i = 0; i < 5; i++) {
            int y = 70 + i * 45;

            c.drawOval(155, y, 250, y + 40, p);
            c.drawOval(250, y + 15, 345, y + 55, p);
        }

        pot(c, p);
    }

    // Draw long succulent leaves
    private static void leaves(Canvas c, Paint p, String color) {

        p.setColor(Color.parseColor(color));

        for (int i = -2; i <= 2; i++) {
            c.save();
            c.rotate(i * 20f, 250, 310);
            c.drawOval(225, 65, 275, 320, p);
            c.restore();
        }

        pot(c, p);
    }

    // Draw a cactus
    private static void cactus(Canvas c, Paint p) {

        p.setColor(Color.rgb(75, 145, 91));

        c.drawRoundRect(new RectF(220, 45, 280, 320),
                30, 30, p);

        c.drawRoundRect(new RectF(150, 110, 195, 235),
                20, 20, p);

        c.drawRoundRect(new RectF(305, 80, 350, 210),
                20, 20, p);

        c.drawRect(175, 195, 250, 235, p);
        c.drawRect(250, 170, 330, 210, p);

        p.setColor(Color.rgb(40, 100, 60));
        p.setStrokeWidth(3);

        for (int y = 75; y < 300; y += 25) {
            c.drawLine(235, y, 225, y - 8, p);
            c.drawLine(265, y, 275, y - 8, p);
        }

        pot(c, p);
    }

    // Draw bamboo
    private static void bamboo(Canvas c, Paint p) {

        for (int i = 0; i < 3; i++) {
            int x = 180 + i * 65;

            p.setColor(Color.rgb(117, 160, 65));
            c.drawRect(x, 40, x + 25, 320, p);

            p.setColor(Color.rgb(67, 115, 45));
            p.setStrokeWidth(4);

            for (int y = 80; y < 320; y += 50) {
                c.drawLine(x, y, x + 25, y, p);
            }

            c.drawOval(x + 15, 90, x + 85, 115, p);
        }

        pot(c, p);
    }

    // Draw a plant pot
    private static void pot(Canvas c, Paint p) {

        p.setColor(Color.rgb(184, 117, 80));

        Path pot = new Path();
        pot.moveTo(170, 300);
        pot.lineTo(330, 300);
        pot.lineTo(310, 375);
        pot.lineTo(190, 375);
        pot.close();

        c.drawPath(pot, p);

        p.setColor(Color.rgb(205, 145, 108));
        c.drawRect(160, 290, 340, 310, p);
    }
}
