package com.example.library.Service;

import com.example.library.Model.Filter.OperatorType;
import com.example.library.Model.Filter.UserFilterType;
import com.example.library.Model.User.User;
import com.example.library.Repository.UserRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private static final Log logger = LogFactory.getLog(UserService.class);

    @Autowired
    private UserRepository userRepository;

    @PersistenceContext
    private EntityManager em;

    public User addStudent(User user) {
        return userRepository.save(user);
    }

    public List<User> filter(String filterBy, String operator, String value) {
        String[] userFilterTypes = filterBy.split(",");
        String[] operators = operator.split(",");
        String[] values = value.split(",");
        StringBuilder query = new StringBuilder();
        for(int i=0;i<operators.length;i++){
            UserFilterType userFilterType = UserFilterType.valueOf(userFilterTypes[i]);
            OperatorType operatorType = OperatorType.valueOf(operators[i]);
            String userValue  = values[i];
            query = query.append(userFilterType).
                    append(operatorType.getValue()).
                    append("'").append(userValue).
                    append("'").append(" and ");
        }
        logger.info("query is {} "+ query);
        Query query1 =  em.createNativeQuery(query.substring(0,query.length()-4), User.class);
        return query1.getResultList();
    }

    public List<User> findByPhone(String userPhone) {
         return userRepository.findByPhone(userPhone);
    }
}
