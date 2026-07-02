package com.jdbc.main;


import com.jdbc.dto.OwnerDTO;
import com.jdbc.service.OwnerService;
import com.jdbc.service.impl.OwnerServiceImpl;
import com.jdbc.util.InputUtil;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class App {

    public static void main(String[] args) {
        App app = new App();
        app.run();
    }

    public void run() {
        OwnerService ownerService=new OwnerServiceImpl();
        System.out.println("Welcome to Petistaan");
        try(Scanner sc=new Scanner(System.in)){
            do {
                int choice= InputUtil.acceptMenuOption(sc);
                switch (choice){
                    case 1:
                        System.out.println("Enter Owner Details");
                        OwnerDTO ownerDTO=InputUtil.acceptOwnerDetailsToSave(sc);
                        ownerService.saveOwner(ownerDTO);
                        System.out.println("Owner details saved successfully");
                        break;
                    case 2:
                        System.out.println("Enter Owner Id: ");
                        int ownerId=InputUtil.acceptOwnerIdToOperate(sc);
                        ownerDTO=ownerService.findOwner(ownerId);
                        System.out.println(ownerId);
                    case 3:
                        ownerId=InputUtil.acceptOwnerIdToOperate(sc);
                        String petName = InputUtil.acceptPetDetailsToUpdate(sc);
                        ownerService.updatePetDetails(ownerId,petName);
                        System.out.println("pet details updated successfully");
                        break;
                    case 4:
                        ownerId=InputUtil.acceptOwnerIdToOperate(sc);
                        ownerService.deleteOwner(ownerId);
                        System.out.println("Owner Deleted Succesfully");
                        break;
                    case 5:
                        ownerService.findAllOwners();
                        List<OwnerDTO> ownerDTOList = ownerService.findAllOwners();
                        ownerDTOList.forEach(System.out::println);
                        break;
                    case 6:
                        String email_id = InputUtil.acceptOwnerEmailIdToOperate(sc);
                        LocalDate petBirthDate = InputUtil.acceptPetBirthDateToOperate(sc);
                        ownerDTOList = ownerService.findOwner(email_id,petBirthDate );
                        ownerDTOList.forEach(System.out::println);
                        return;

                }
            }while(InputUtil.wantToContinue(sc));
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

    }

}