package realRole;

import javax.swing.ImageIcon;

import game.GameJFrame;
import realSkill.SkillJianXiong;
import role.Role;

public class RoleCaoCao extends Role{

	public RoleCaoCao(GameJFrame gameJFrame) {
		super("曹操", new SkillJianXiong(gameJFrame), 4, gameJFrame);
	}

	/**显示gui*/
	public void paintRole(){
		this.setIcon(new ImageIcon("src/images/P_caocao.jpg"));
	}
}
