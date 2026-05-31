package org.example.chatapp;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;

public class ServerController {

    DataInputStream dataInputStream;
    DataOutputStream dataOutputStream;

    @FXML private TextArea txtArea;
    @FXML private TextField txtMessage;

    public void initialize() {
        new Thread(() -> {
            try {
                ServerSocket serverSocket = new ServerSocket(4000);
                txtArea.appendText("Server started\n");
                Socket socket = serverSocket.accept();
                txtArea.appendText("Client connected\n");

                dataInputStream = new DataInputStream(socket.getInputStream());
                dataOutputStream = new DataOutputStream(socket.getOutputStream());

                while (true) {
                    String message = dataInputStream.readUTF();
                    Platform.runLater(() ->
                            txtArea.appendText("Client : " + message + "\n")
                    );
                }

            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }).start();
    }

    @FXML
    void sendOnAction(ActionEvent event) throws IOException {
        dataOutputStream.writeUTF(txtMessage.getText());
        dataOutputStream.flush();
        txtMessage.clear();
    }
}