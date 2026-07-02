package com.jdbc.util;


import com.jdbc.dto.OwnerDTO;
import com.jdbc.service.OwnerService;
import com.jdbc.service.impl.OwnerServiceImpl;
import com.jdbc.util.InputUtil;

import java.util.Scanner;


public class App {

    public static void main(String[] args) {
        App app = new App();
        app.run();
    }

    public void run() {
        OwnerService ownerService = new OwnerServiceImpl();
        System.out.println("welcome to petistaan");
        try(Scanner sc = new Scanner(System.in)){
            do {
                int choice = InputUtil.acceptMenuOption(sc);
                switch(choice){
                    case 1:
                        System.out.println("Enter Owner Details");
                        OwnerDTO ownerDTO = InputUtil.acceptOwnerDetailsToSave(sc);
                        ownerService.saveOwner(ownerDTO);
                        System.out.println("Owner details saved successfully");
                        break;
                    default:
                        System.out.println("Invalid choice");
                        break;
                    case 2:
                        int ownerID = InputUtil.acceptOwnerIdToOperate(sc);
                        ownerDTO = ownerService.findOwner(ownerID);
                        System.out.println();
                }


            }while(InputUtil.wantToContinue(sc));

        }catch (Exception e){
            System.out.println(e.getMessage());

        }

    }

}