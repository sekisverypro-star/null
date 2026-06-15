package com.v0id.vomod.client;

import org.lwjgl.util.tinyfd.TinyFileDialogs;
import java.util.Random;

public class NativeAlertHelper {
    private static final Random RANDOM = new Random();

    private static final String[][] DIALOGS = {
        {"Folder Access Denied", "You need permission to perform this action.\n\nnull"},
        {"null", "Hello."},
        {"Error", "print"},
        {"Windows Security", "An unknown error has occurred."},
        {"Error", "Access violation at 0x00000000: Write to address 0x00000000."},
        {"Warning", "User. I know you're there."},
        {"Origin", "THIS IS AN ARG ISN█T IT?"},
        {"corrupt", "nullnullnullnullnullnullnullnullnullnullnulll"},
        {"OS245", "I told you not to come back."}
    };

    public static void showFolderAccessDenied() {
        Thread thread = new Thread(() -> {
            try {
                int index = RANDOM.nextInt(DIALOGS.length);
                String title = DIALOGS[index][0];
                String message = DIALOGS[index][1];
                
                TinyFileDialogs.tinyfd_messageBox(
                    title, 
                    message, 
                    "ok", 
                    "error", 
                    true
                );
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
        thread.setDaemon(true);
        thread.start();
    }
}
