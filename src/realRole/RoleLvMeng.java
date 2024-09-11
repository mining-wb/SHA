package realRole;

import game.GameJFrame;
import role.Role;
import skill.Skill;

import javax.swing.*;

public class RoleLvMeng extends Role {
    public RoleLvMeng(GameJFrame gameJFrame) {
        super("吕蒙",new Skill("克己", null, "可以跳过弃牌阶段"), 4, gameJFrame);
    }
    public void paintRole(){
        this.setIcon(new ImageIcon("src/images/P_lvmeng.jpg"));
    }
}
