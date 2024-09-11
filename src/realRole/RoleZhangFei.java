package realRole;

import javax.swing.ImageIcon;

import game.GameJFrame;
import realSkill.SkillPaoXiao;
import role.Role;


public class RoleZhangFei extends Role{
	
	public RoleZhangFei(GameJFrame gameJFrame) {
		super("张飞", new SkillPaoXiao(gameJFrame), 4, gameJFrame);
	}

	public void paintRole(){
        this.setIcon(new ImageIcon("src/images/P_zhangfei.jpg"));
    }
}
