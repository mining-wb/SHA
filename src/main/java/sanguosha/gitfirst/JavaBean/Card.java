package sanguosha.gitfirst.JavaBean;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import sanguosha.gitfirst.SanGuoShaApplication;

public  class Card {
  private Image image;
    private ImageView view = new ImageView(image);
    private String name;
    /**
     * 红色为true
     * 否则为false
     */
    private boolean color;
    private boolean hasTarget;
    private int rank;
    private String type;

    public Card(String name, boolean color, boolean hasTarget, int rank, String type) {
        this.name = name;
        this.color = color;
        this.hasTarget = hasTarget;
        this.rank = rank;
        this.type = type;
        /**
         *
        image  = new Image(SanGuoShaApplication.class.getResource(getPath()).toString());

         */
         }

    public String getPath()
    {
        String ans = new String("images/");
        ans = ans + name;
        ans = ans + "_";
        ans = ans + rank;
        ans = ans + "_";
        ans = ans + type;
        return ans;
    }

    public Card(String name) {
        this.name = name;
    }
    public Card() {

    }
    public String getName() {
        return name;
    }

    public CardColor getColor() {
        return CardColor.DIAMOND;
    }

    public ImageView getView() {
        return view;
    }

    public void setView(ImageView view) {
        this.view = view;
    }

    public boolean isHasTarget() {
        return hasTarget;
    }

    public void setHasTarget(boolean hasTarget) {
        this.hasTarget = hasTarget;
    }
}