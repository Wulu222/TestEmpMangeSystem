import com.wangdapao.po.Employee;
import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;
import org.junit.Before;
import org.junit.Test;

import java.io.InputStream;

public class TestEmpManager {

    SqlSessionFactory sqlSessionFactory;
    @Before
    public void init() throws Exception{
        String resource = "mybatis-config.xml";
        InputStream inputStream = Resources.getResourceAsStream(resource);
        sqlSessionFactory = new SqlSessionFactoryBuilder().build(inputStream);
    }
    
    @Test
    public void testGetEmpById(){
        SqlSession getEmpById = sqlSessionFactory.openSession();
        Object employee = getEmpById.selectOne("getEmpById", 1);
        System.out.println(employee);

        getEmpById.commit();
        getEmpById.close();
    }

    @Test
    public void insertEmp(){
        SqlSession insertEmp = sqlSessionFactory.openSession();
        Employee employee = new Employee(4, "wangdapao", 18, "boss");
        int insert = insertEmp.insert("insertEmp", employee);
        System.out.println(insert);
        insertEmp.commit();
        insertEmp.close();
    }

    @Test
    public void updateEmp(){
        SqlSession updateEmp = sqlSessionFactory.openSession();
        Employee employee = new Employee(4, "王大炮", 22, "boss");
        int update = updateEmp.update("updateEmp", employee);
        System.out.println(update);
        updateEmp.commit();
        updateEmp.close();
    }

    @Test
    public void deleteEmp(){
        SqlSession deleteEmp = sqlSessionFactory.openSession();
        int delete = deleteEmp.delete("deleteEmp", 4);
        System.out.println(delete);
        deleteEmp.commit();
        deleteEmp.close();
    }

}
