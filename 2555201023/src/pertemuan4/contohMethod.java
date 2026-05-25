/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pertemuan4;

/**
 *
 * @author aan
 */
public class contohMethod {
    

    public static void main(String[] args) {
        contohMethod prosedur = new contohMethod();
        contohMethod Fungsi = new contohMethod();
        prosedur.luasPersegiPanjang();
        Fungsi.luasPersegi();
        System.out.println("Luas persegi :" + Fungsi.luasPersegi());
        
           }

//    prosedur
  void luasPersegiPanjang () {
    
        int p = 14;
        int l = 5;
        int L = p*l;
        
        System.out.println("Luas persegi panjang :" + L);
}
//  contoh fungsi
  
  int luasPersegi(){
  int sisi = 10;
  int L = sisi*sisi;
   
  return L;
  
 
  }
  
}
 