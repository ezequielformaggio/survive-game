// Source code is decompiled from a .class file using FernFlower decompiler (from Intellij IDEA).
import java.util.ArrayList;
import java.util.Arrays;

public class Map {
   int height;
   int width;
   String[][] matriz;

   public Map(int height, int width) {
      this.height = height;
      this.width = width;
      this.matriz = new String[this.width][this.height];
   }

   public int getHeight() {
      return this.height;
   }

   public int getWidth() {
      return this.width;
   }

   public void print() {
      for (int j = 0; j < this.height; ++j) {
         for (int i = 0; i < this.width; ++i) {
            System.out.print(this.matriz[i][j] + " ");
         }
         System.out.println();
      }
   }

   public void update(ArrayList<Tangible> tangibles) {
      this.resetMatriz();

      for(Tangible tangible : tangibles) {
         Coordinates coordinates = tangible.getCoordinates();
         String name = tangible.getReference();
         this.matriz[coordinates.x][coordinates.y] = name;
      }

   }

   public void resetMatriz() {
      for(int i = 0; i < this.width; ++i) {
         for(int j = 0; j < this.height; ++j) {
            this.matriz[i][j] = "o";
         }
      }

   }
}
