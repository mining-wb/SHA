package realRole;

import game.GameJFrame;
import role.Role;
import skill.Skill;

import javax.swing.*;

public class RoleLuXun extends Role {
    public RoleLuXun(GameJFrame gameJFrame) {
        super("陆逊",new Skill("连营", null, "失去最后一张手牌后可以再摸一张"), 3, gameJFrame);
    }
    public void paintRole(){
        this.setIcon(new ImageIcon("src/images/P_luxun.jpg"));
    }
}

