package com.example.demospringorm.Service;

import com.example.demospringorm.Entity.Customer;
import com.example.demospringorm.Repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@Service
public class CustomerService {

    @Autowired
    private CustomerRepository customerRepository;

    @Transactional
    public void testAllQueries() {
        Customer c1 = new Customer(); c1.setName("An Nguyen"); c1.setAge(25); c1.setEmail("an@gmail.com"); c1.setSDT("0123456789");
        Customer c2 = new Customer(); c2.setName("Binh Tran"); c2.setAge(30); c2.setEmail("binh@yahoo.com"); c2.setSDT("0919876543");
        Customer c3 = new Customer(); c3.setName("An Nguyen"); c3.setAge(25); c3.setEmail("an2@gmail.com"); c3.setSDT("0900000000");
        Customer c4 = new Customer(); c4.setName("Cuong Le"); c4.setAge(18); c4.setEmail("cuong@mail.com"); c4.setSDT("0155555555");
        Customer c5 = new Customer(); c5.setName("Dat Pham"); c5.setAge(40); c5.setEmail("dat@google.com"); c5.setSDT("0987654321");
        Customer c6 = new Customer(); c6.setName("Dat Pham"); c6.setAge(30); c6.setEmail("dat2@google.com"); c6.setSDT("0999999999");

        customerRepository.deleteAll();
        customerRepository.saveAll(Arrays.asList(c1, c2, c3, c4, c5, c6));

        System.out.println("Tổng KH: " + customerRepository.count());
        System.out.println("Tên 'An Nguyen': " + customerRepository.findByName("An Nguyen"));
        System.out.println("Tuổi > 25: " + customerRepository.findByAgeGreaterThan(25));
    }

    private String formatObjectArray(List<Object[]> list) {
        if (list == null || list.isEmpty()) return "[]";
        StringBuilder sb = new StringBuilder("[");
        for (Object[] row : list) sb.append(Arrays.toString(row)).append(", ");
        sb.setLength(sb.length() - 2);
        sb.append("]");
        return sb.toString();
    }
}
