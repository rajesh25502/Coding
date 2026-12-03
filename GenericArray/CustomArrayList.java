//import java.util.Iterable;
package GenericArray;

public class CustomArrayList
{
    public static void fun()
    {
        Employee emp=new Employee(1, "GenericArray");
        GenericArrayList<Employee> list=new GenericArrayList<Employee>();
        list.add(emp);
        // list.add(1);
        // list.add(2);
        // list.add(3);

        // Iterator<Integer> itr=list.iterator();
        // while(itr.hasNext())
        // {
        //     System.out.print(itr.next()+" ");
        // }
        for(Employee el:list)
        {
            System.out.print(el.getId()+" "+el.getName());
        }
    }
    private static class Employee
    {
        private Integer id;
        private String name;
        public Employee(Integer id,String name)
        {
            this.id=id;
            this.name=name;
        }

        public Integer getId()
        {
            return this.id;
        }
        public String getName()
        {
            return this.name;
        }
    }
}
