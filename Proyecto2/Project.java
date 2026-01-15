import java.io.*;
import java.nio.file.*;
import java.util.Arrays;
public class Project
{
    private byte[] data;
    static int rows = 0;
    private static int[][] chordsValues;
    public Project(String cancion)
    {
        Path path = Paths.get(cancion);
        try {
            data = Files.readAllBytes(path);
        } catch(IOException e){
            System.err.println("Unable to open file");
        }
        
        rows = (data.length)/88;
        //rows = 5;
        int dataElement = 0;
        chordsValues = emptyTable(rows,88);
        //int chordsValues[][] = {{5,0,3,8,0,1,0,4,1,6,1,2,8,0,4,4,0,7,0,5,0,0,5,7,0,0,2,9,0,9,0,2,0,0,0,0,1,0,2,3,0,9,0,3,0,0,6,0,4,0,2,6,2,9,0,7,0,0,1,0,3,3,4,9,3,1,2,4,1,0,1,0,0,3,0,2,0,1,2,6,0,1,9,1,0,0,4,2},
                     //{7,2,0,2,0,5,0,8,1,1,6,0,4,0,5,8,9,1,0,7,0,0,9,0,4,3,5,4,5,7,7,5,4,3,0,1,2,0,7,2,6,1,0,6,0,2,8,0,4,1,5,2,0,5,0,0,0,5,7,0,3,0,4,8,0,9,0,6,0,0,1,0,2,7,2,4,0,8,0,0,0,0,0,5,4,0,9,7},
                     //{1,0,2,8,0,6,0,6,2,0,3,0,9,0,7,8,4,5,2,2,0,0,6,9,4,0,0,9,2,5,5,3,0,0,6,7,9,0,8,1,6,7,5,2,1,0,0,1,2,5,4,1,0,4,2,8,0,0,0,3,9,3,7,1,0,4,0,0,4,0,0,4,3,1,3,1,0,2,2,7,0,0,0,4,6,0,4,0},
                     //{7,0,4,5,5,5,8,0,0,0,0,0,2,1,5,1,0,9,1,0,3,6,2,7,4,0,6,1,0,1,1,2,4,0,6,7,4,2,1,7,0,0,4,8,0,0,5,0,6,4,5,6,0,5,0,7,2,0,5,0,8,6,9,8,0,7,0,5,0,0,6,0,1,0,1,9,3,8,4,0,0,2,3,8,7,3,0,8},
                     //{6,2,4,6,8,1,0,9,4,9,1,0,5,4,7,4,1,1,9,5,0,2,5,1,0,2,6,9,6,3,0,8,0,8,3,0,4,4,1,6,2,5,0,9,5,1,0,0,2,3,4,6,4,9,7,4,4,1,2,7,3,1,0,7,2,3,3,5,6,6,4,8,4,0,6,2,5,5,6,2,3,0,9,3,4,0,3,8}};
        for(int y = 0; y < rows; y++){
            for(int x = 0; x < 88; x++){
                int intensity = (int)(data[dataElement] & 0b11111111);
                chordsValues[y][x] = intensity;
                dataElement++;
            }
        }
        
        
        
        
        
        //System.out.println("Matriz original");
        //for(int x = 0; x < chordsValues.length; x++){
            //System.out.println(Arrays.toString(chordsValues[x]));
        //}
        //System.out.println("Paso 1: Suma de clases");
        //for(int x = 0; x < chordsValues.length; x++){
            //System.out.println(Arrays.toString(MatrizB[x]));
        //}
        //System.out.println("Paso 2: Centroide");
        //for(int x = 0; x < chordsValues.length; x++){
            //System.out.println(Arrays.toString(MatrizA[x]));
        //}
        //System.out.println("Paso 3: Acomodo de clases por volumen y filtro");
        //for(int x = 0; x < chordsValues.length; x++){
            //System.out.println(Arrays.toString(MatrizC[x]));
        //}
        //System.out.println("Paso 4: Clases relativas a la de mayor volumen");
        //for(int x = 0; x < chordsValues.length; x++){
            //System.out.println(Arrays.toString(MatrizD[x]));
        //}
        //System.out.println("Paso 5: Vibrato");
        //for(int x = 0; x < chordsValues.length; x++){
            //System.out.println(Arrays.toString(MatrizE[x]));
        //}
        //System.out.println("Paso 5: Diferencia módulo 12");
        //for(int x = 0; x < chordsValues.length; x++){
            //System.out.println(Arrays.toString(MatrizF[x]));
        //}
        //System.out.println(" ");
        //for(int x = 0; x < Acordes.length; x++){
            //System.out.println(Acordes[x]);
        //}
        
    }
    
    public static int[][] notCar(){
        int[][] MatrizA = centMat(12,chordsValues); 
        return MatrizA;
    }
    
    public static int[][] classOrd(){
        int[][] MatrizB = sumMat(chordsValues, 12);
        int[][] MatrizC = orderCols(MatrizB);
        MatrizC = volFilter(MatrizC);
        int[][] MatrizD = orderClass(MatrizB, MatrizC);
        return MatrizD;
    }
    
    public static String[] obtAcordes(){
        int[][] MatrizB = sumMat(chordsValues, 12);
        int[][] MatrizC = orderCols(MatrizB);
        MatrizC = volFilter(MatrizC);
        int[][] MatrizD = orderClass(MatrizB, MatrizC);
        int[][] MatrizE = vibratoFilter(MatrizB, MatrizD);
        int[][] MatrizF = modMat(MatrizE, MatrizD);
        String [] Acordes = convString(MatrizF);
        return Acordes;
    }
    
    private static int[][] centMat(int jump, int[][] Matrix){
        int[][] output = new int[Matrix.length][jump];
        for(int y = 0; y < Matrix.length; y++){
            boolean allCols = false;
            int fstValue = 0;
            int prom = 0;
            while(!allCols){
                for(int x = fstValue; x < Matrix[0].length; x += jump){
                    output[y][fstValue] += (Matrix[y][x]) * x;
                    prom += Matrix[y][x];
                }
                if(prom != 0){
                  output[y][fstValue] /= prom;  
                }else{
                    output[y][fstValue] =  0;
                }
                fstValue ++;
                if(fstValue >= jump){
                    allCols = true;
                }
            }
        }
        
        for(int y = 0; y < output.length; y++){
            double dif = 0;
            boolean allJump = false;
            int fstCol = 0;
            while(!allJump){
                double minDif = 88;
                int cent = fstCol;
                for(int x = fstCol; x < Matrix[0].length; x +=jump){
                    dif = (output[y][fstCol] - x);
                    if(dif < 0){
                        dif *= -1;
                    }
                    if(dif < minDif){
                        minDif = dif;
                        cent = x;
                    }
                }
                output[y][fstCol] = cent;
                fstCol ++;
                if(fstCol >= jump){
                    allJump = true;
                }
            }         
        }
        return output;
    }
    
    private static int [][] sumMat (int [][] Matrix, int jump){
        int[][] output = new int[Matrix.length][jump];
        for(int y = 0; y < Matrix.length; y++){
            boolean allCols = false;
            int fstValue = 0;
            while(!allCols){
                for(int x = fstValue; x < Matrix[0].length; x += jump){
                    output[y][fstValue] += Matrix[y][x];
                }
                fstValue++;
                if(fstValue >= jump){
                    allCols = true;
                }
            }
        }
        return output;
    }
    
    private static int [][] orderCols(int [][] Matrix){
        int[][]output  = new int[Matrix.length][Matrix[0].length];
        
        for(int y = 0; y < Matrix.length; y++){
            for(int x = 0; x < Matrix[0].length; x++){
                output[y][x] = Matrix[y][x];
            }
        }
        
        for( int y=0; y < output.length; y++){
            for(int x=0; x < output[0].length; x++){
                for(int target =0;  target < output[0].length; target++){
                    if(output[y][x] > output[y][target]){
                        int memory = output[y][x];
                        output[y][x] = output[y][target];
                        output[y][target] = memory;
                    }
                }
            }
        }
        return output;
    }
    
    private static int[][] orderClass(int[][] inputMat, int[][] refMat){
        int[][] output = new int[inputMat.length][inputMat[0].length];
        for(int y = 0; y < refMat.length; y++){
            for(int x = 0; x < refMat[0].length; x++){
                for(int target = 0; target < inputMat[0].length; target++){
                    if(refMat[y][x] == inputMat[y][target]){
                        boolean repClass = false;
                        for(int i = 0; i < output[0].length; i++){
                            if(target == output[y][i]){
                                repClass = true;
                            }
                        }
                        
                        if(!repClass){
                            output[y][x] = target;
                        }
                        
                        if(refMat[y][x] == 0){
                            output[y][x] = 0;
                        }
                    }
                }
            }
        }
        return output;
    }
    
    private static int[][] emptyTable(int rows, int cols){
        int[][] output = new int[rows][cols];
        for(int y = 0; y < rows; y++){
            for(int x = 0; x < cols; x++){
                output[y][x] = 0;
            }
        }
        return output;
    }
    
    private static int[][] modMat(int[][] inputMat, int[][] compMat){
        int[][] output = new int[rows][5];
        for(int y = 0; y < inputMat.length; y++ ){
            for(int x = 1; x < 6; x++){
                int dif = 0;
                boolean noNote = false;
                if(inputMat[y][x] == 0 && inputMat[y][x] != compMat[y][x]){
                    noNote = true;
                    dif = 12;
                }
                if(!noNote){
                    dif = inputMat[y][x] - inputMat[y][0];
                    if(dif < 0){
                        dif = 12 + dif;
                    }
                }
                output[y][x-1] = dif;
            }
        }
        return output;
    }
    
    private static int[][] vibratoFilter(int[][] volMat, int[][] classMat){
        int[][] output = new int[classMat.length][classMat[0].length];
        
        for(int y = 0; y < output.length; y++){
            for(int x = 0; x < output[0].length; x++){
                output[y][x] = classMat[y][x];
            }
        }
        
        for(int y = 0; y < volMat.length; y++){
            for(int x = 1; x < volMat[0].length - 1; x++){
                int repPos = 0;
                if(volMat[y][x-1] < volMat[y][x]){
                    repPos = x-1;
                    for(int i = 0; i < output[0].length; i++){
                        if(output[y][i] == repPos){
                            output[y][i] = 0;
                        }
                    }
                }
                if(volMat[y][x+1] < volMat[y][x]){
                    repPos = x+1;
                    for(int i = 0; i < output[0].length; i++){
                        if(output[y][i] == repPos){
                            output[y][i] = 0;
                        }
                    }
                }
            }
        }
        
        for(int y = 0; y < volMat.length; y++){
            for(int x = 2; x < volMat[0].length - 2; x++){
                int repPos = 0;
                if(volMat[y][x-2] < ((volMat[y][x])/3)){
                    repPos = x-2;
                    for(int i = 0; i < output[0].length; i++){
                        if(output[y][i] == repPos){
                            output[y][i] = 0;
                        }
                    }
                }
                if(volMat[y][x+2] < ((volMat[y][x])/3)){
                    repPos = x+2;
                    for(int i = 0; i < output[0].length; i++){
                        if(output[y][i] == repPos){
                            output[y][i] = 0;
                        }
                    }
                }
            }
        }
        
        return output;
        } 
    
    private static int [][] volFilter(int [][] Matrix){
        for( int i=0; i < Matrix.length; i++){
            int sumaFilas = 0;
            for( int j=0; j < Matrix[0].length; j++){
                sumaFilas += Matrix[i][j];
            }
            double key= sumaFilas * 0.045;
            for (int y=0; y < Matrix[0].length; y++){
                if (Matrix[i][y]<key){
                    Matrix[i][y]=0;
                }
            }
            sumaFilas =0;
        }
        return Matrix;
    }
    
    public static String [] convString(int [][] Matrix){
        String [] acordes = new String [rows];
        for (int x=0; x< Matrix.length; x++){
            for (int y=0; y<Matrix[0].length-1; y++){
                for (int z=y+1; z<Matrix[0].length; z++){
                    if (Matrix[x][y]==Matrix[x][z]){
                        Matrix[x][z]=12;
                    }
                }
            }
        }
        
        for (int x=0; x< Matrix.length; x++){
            char [] Word = new char [5];
            int charPos = 0;
            for (int y=0; y<Matrix[0].length; y++){
                if (Matrix[x][y]==10){
                    Word [charPos]='A';
                    charPos++;
                }
                else if (Matrix[x][y]==11){
                    Word [charPos]='B';
                    charPos++;
                }
                else if (Matrix [x][y]==0 || Matrix[x][y] == 12){
                    charPos +=0;
                }
                else{
                    Word [charPos] = Character.forDigit(Matrix[x][y],10);
                    charPos++;
                }
            }
            if(charPos == 0){
                String acorde = "0";
                acordes[x] = acorde;
            }else{
                String acorde = String.valueOf(Word);
                acordes[x]=acorde;
            }
        }
        
        return acordes;
    }
}
