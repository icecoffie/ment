package Mentari;
import java.util.Scanner;

public class Pertemuan_3 {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        
        String[] nim = new String[100];
        String[] nama = new String[100];
        double[] uts = new double[100];
        double[] uas = new double[100];
        double[] rata = new double[100];
        String[] grade = new String[100];
        
        int jumlah = 0;
        int menu;
        
        do{
            System.out.println("\n==============MENU==============");
            System.out.println("1. Input Data ");
            System.out.println("2. Tampil Data ");
            System.out.println("3. Keluar ");
            System.out.println("================================");
            System.out.print("Pilihan Menu : ");
                menu = input.nextInt();
                input.nextLine();
            
            switch(menu){
                case 1 -> { 
                    System.out.println("\n===== Input Data Mahasiswa =====");
                    System.out.print("Nama \t\t: "); nama[jumlah] = input.nextLine();
                    System.out.print("Nim \t\t: "); nim[jumlah] = input.nextLine();
                    System.out.print("Nilai UTS \t: "); uts[jumlah] = input.nextDouble();
                    System.out.print("Nilai UAS \t: "); uas[jumlah] = input.nextDouble();
                    
                    rata[jumlah] = (uts[jumlah] + uas[jumlah])/2;
                    
                    if(rata[jumlah] >= 80){
                        grade[jumlah] = "A";
                    }else if(rata[jumlah] >= 70){
                        grade[jumlah] = "B";
                    }else if(rata[jumlah] >= 60){
                        grade[jumlah] = "C";
                    }else if(rata[jumlah] >= 50){
                        grade[jumlah] = "D";
                    }else{
                        grade[jumlah] = "E";
                    }
                    
                    jumlah++;
                }
                    
                case 2 -> {
                    System.out.println("\n==================================================================");
                    System.out.printf("%-5s %-10s %-18s %-6s %-6s %-6s %-6s\n",
                            "No","NIM","Nama","UTS","UAS","Rata","Grade");
                    System.out.println("==================================================================");

                    for(int i=0; i<jumlah; i++){
                        System.out.printf("%-5s %-10s %-18s %-6.1f %-6.1f %-6.1f %-6s\n",
                                (i+1) + ".", nim[i], nama[i], uts[i], uas[i], rata[i], grade[i]);
                    }

                    System.out.println("==================================================================");
                }
                
                case 3 -> System.out.println("\nProgram selesai.");

                default -> System.out.println("Menu tidak tersedia.");
            }
        }while(menu != 3);
    }
}
