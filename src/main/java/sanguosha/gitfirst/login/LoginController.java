package sanguosha.gitfirst.login;

import javafx.fxml.FXML;
import javafx.scene.Parent;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import sanguosha.gitfirst.GameView;
import sanguosha.gitfirst.SanGuoShaApplication;

import java.io.IOException;

public class LoginController {

    @FXML
    private TextField usernameField;

    @FXML
    private PasswordField passwordField;
    SanGuoShaApplication sanGuoShaApplication;
    // 登录按钮处理逻辑
    @FXML
    private void handleLogin() {
        String username = usernameField.getText();
        String password = passwordField.getText();
        if (DatabaseUtils.login(username, password)) {
            showAlert("Login Successful");
//            openMainAppWindow();  // 打开主应用界面

            FXMLLoader fxmlLoader = new FXMLLoader(SanGuoShaApplication.class.getResource("game-view.fxml"));
            Parent root = null;
            try {
                root = fxmlLoader.load();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            GameView gameView = fxmlLoader.getController();

            // 确保 gameView 不为 null

            gameView.addListener();


            Scene scene = new Scene(root,1334,750);
            Stage gameStage = new Stage();
            gameStage.setScene(scene);
            gameStage.setTitle("三国杀");
            gameStage.setResizable(false);
             gameStage.show();

        } else {
            showAlert("Login Failed");
        }
    }

    // 打开注册窗口
    @FXML
    private void openRegister() throws Exception {
        Stage stage = new Stage();
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/sanguosha/gitfirst/register.fxml")); // 绝对路径

        Scene scene = new Scene(loader.load());
        stage.setTitle("Register");
        stage.setScene(scene);
        stage.show();
    }

    // 提示框
    private void showAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setContentText(message);
        alert.showAndWait();
    }

    // 打开主应用窗口（登录成功后）
    private void openMainAppWindow() {
        // 你可以在这里实现登录后的主应用窗口逻辑
        showAlert("Welcome to the main application!");

    }
}
