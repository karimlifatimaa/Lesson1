package lesson1;

public class Backup {
    public static void main(String[] args) {

        int[] ids = {1,2,4,5};
        int[] backupIds = new int[ids.length];

        for (int i = 0 ; i<ids.length ; i++){
            backupIds[i] = ids[i];
        }

        for(int id : backupIds){
            System.out.println(id);
        }
    }
}
