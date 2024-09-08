package sanguosha.gitfirst.front;

import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import sanguosha.gitfirst.JavaBean.Card;
import sanguosha.gitfirst.SanGuoShaApplication;

public class VisualCard {
    private Image backgrundImage = new Image(SanGuoShaApplication.class.getResource("image/background/oltianhou_heart_bg.jpg").toString());
    private Image contentImage;
    private String name;
    private int rank;
    private String color;
    private String type;
    private Canvas canvas = new Canvas(150, 180);
    private GraphicsContext gc = canvas.getGraphicsContext2D();
    public Canvas getCanvas() {
        return canvas;
    }

    public void setCanvas(Canvas canvas) {
        this.canvas = canvas;
    }

    public GraphicsContext getGc() {
        return gc;
    }

    public void setGc(GraphicsContext gc) {
        this.gc = gc;
    }

    private void drawImages(GraphicsContext gc, Image[] images,String[] ss,int rank) {
        double yOffset = 0; // Y轴偏移量
        gc.drawImage(images[0],
                0, 0, images[0].getWidth(), images[0].getHeight(), // 源区域
                0, 0, 150, 180); // 目标区域
        gc.drawImage(images[1],
                0, 0, images[1].getWidth(), images[1].getHeight(), // 源区域
                25, 55, 125  , 155); // 目标区域
       for (Image img : images) {
            if (yOffset + img.getHeight() > gc.getCanvas().getHeight()) {
                break; // 如果下一个图像超出Canvas高度，停止绘制
            }
            gc.drawImage(img, 0, yOffset); // 在指定位置绘制图像
            yOffset += img.getHeight(); // 更新Y轴偏移量
       }

    }
    public VisualCard(Card card)
    {

    }

    public VisualCard()
    {
        setContentImage(new Image(SanGuoShaApplication.class.getResource("image/card/bintieshuangji.png").toString()));
        setColor("♥");
        setRank(2);
        setType("[ 锦 囊 牌 ]");
        drawImages(gc, new Image[]{backgrundImage,contentImage},new String[]{type,color},rank);
    }

    public Image getContentImage() {
        return contentImage;
    }

    public void setContentImage(Image contentImage) {
        this.contentImage = contentImage;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getRank() {
        return rank;
    }

    public void setRank(int rank) {
        this.rank = rank;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = String.valueOf(color);
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public Image getBackgrundImage() {
        return backgrundImage;
    }

    public void setBackgrundImage(Image backgrundImage) {
        this.backgrundImage = backgrundImage;
    }
}
