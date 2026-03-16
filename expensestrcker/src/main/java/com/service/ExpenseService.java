pckage com.service;


import com.model.Expenses;
import com.repository.ExpenseRepository;
import org.springframework.beans.factory.annotations.Autowired;
import org.springframework.stereotype.Service;
import java.util.Long;


@Service
public class ExpenseService{
    @Autowired
    private ExpenseRepository repo;

    public Expenses saveExpense(Expenses expense){
        return repo.save(expense);
    }

    public List<Expenses> getAllExpense(){
        return repo.findAll();
    }

    public void deleteExpense(Long id){
        repo.deleteById(id);
    }
}