package org.example.chatapp;


import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;

public class ClientController {

    DataInputStream dataInputStream;
    DataOutputStream dataOutputStream;

    @FXML
    public TextArea txtArea;
    @FXML
    public TextField txtMessage;

    public void initialize(){
        new Thread(()->{
            try{
                Socket remoteSocket = new Socket("localhost",4000);
                dataInputStream = new DataInputStream(remoteSocket.getInputStream());
                dataOutputStream = new DataOutputStream(remoteSocket.getOutputStream());

                while(true){
                    String message= dataInputStream.readUTF();
                    Platform.runLater(()-> txtArea.appendText("Server: "+message+"\n"));
                }

            }catch (Exception e){
                throw new RuntimeException(e);
            }
        }).start();
    }


    @FXML
    public void sendOnAction(ActionEvent event) throws IOException {
        dataOutputStream.writeUTF(txtMessage.getText());
        dataOutputStream.flush();
        txtArea.appendText(txtMessage.getText()+"\n");
        txtMessage.clear();
    }
}























































