package Services;

import Entity.BorrowRecord;
import Entity.Patron;

import java.util.ArrayList;
import java.util.List;

public class PatronService {
    List<Patron> patronList;

    public PatronService() {
        patronList = new ArrayList<>();
    }
    public void registerPatron(Patron patron){
        Patron existingpatron = getPatronById(patron.getId());
        if(existingpatron !=null){
            System.out.println("Patron is already available");
            return;
        }
        patronList.add(patron);
    }
    public Patron getPatronById(int id){
        for(Patron existingpatron : patronList){
            if(existingpatron.getId() == id){
                return existingpatron;
            }
        }
        return null;
    }
    public void updatePatronDetails(Patron patron){
        Patron existingpatron = getPatronById(patron.getId());
        if(existingpatron==null){
            System.out.println("Patron is not available create a new patron");
            return;
        }
        existingpatron.setName(patron.getName());
        existingpatron.setContactNumber(patron.getContactNumber());
        existingpatron.setAddress(patron.getAddress());
    }
    public List<BorrowRecord> getBorrowingHistory(List<BorrowRecord> allrecord, int patronid){
        List<BorrowRecord> result = new ArrayList<>();
        for(BorrowRecord borrowRecord : allrecord){
            if(borrowRecord.getPatron().getId()== patronid){
                result.add(borrowRecord);
            }
        }
        return result;
    }


}
