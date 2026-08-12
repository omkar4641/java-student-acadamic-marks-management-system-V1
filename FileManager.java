
import java.io.File;
import java.io.IOException;



import java.io.FileReader;
import java.io.FileWriter;
import java.io.BufferedReader;
import java.io.BufferedWriter;

public class FileManager {

    public static void createFile()
    {
            try{
                File file=new File("Student.txt");
                file.createNewFile();
            }catch(IOException e)
                {
                    System.out.println("File corrupted!!");
                }
    }

    public static void loadStudents()
    {
            try{
                FileReader fileread=new FileReader("Student.txt");
                BufferedReader br=new BufferedReader(fileread);
                String line;
                while((line=br.readLine())!=null)      //line=br.readLine(); thsi is a cursor to line of student.txt
                {
                    String[] part=line.split(",");      //makes array of string as part={101,"Omkar",90,98,88,98,90},this array will have 6(size-1) index.

                    int roll = Integer.parseInt(part[0]);     //Type conversion,cause we need "Int" but we have rollno into string in student.txt
                    String name=part[1];
                    float marks[]=new float[5];
                    for(int i=2;i<7;i++)
                    {
                        marks[i-2]=(Float.parseFloat(part[i]));
                    }

                    float avg=Teacher.Avg(marks);
                    
                    Student s=new Student(roll, name, marks, avg);
                    Teacher.manage.add(s);

                }
                br.close();
                    
                }catch(IOException a)
                    {
                        System.out.println("Unexpected error occured During reading of file");
                        System.out.println("Error:"+a.getMessage());
                }
    }

    public static void saveStudent()
    {
        try{
        FileWriter fileWriter=new FileWriter("Student.txt");
        BufferedWriter br=new BufferedWriter(fileWriter);
            for(int i=0;i<Teacher.manage.size();i++)
                {
                    String s="";
                    s+=Teacher.manage.get(i).rollNo;
                    s+=",";
                    s+=Teacher.manage.get(i).name;
                    s+=",";
                        for(int j=0;j<Teacher.subjects.length;j++)
                            {
                                s+=Teacher.manage.get(i).marks[j];
                                if(j==4)break;
                                s+=",";
                            }
                s+="\n";
            br.write(s);
                }
            br.close();
    }catch(IOException a)
        {
            System.out.println("Error:"+a.getMessage());
        }
    }
}
