package com.krf.project.service;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

import com.krf.project.repository.Table1Repository;
import com.krf.project.repository.Table2Repository;
import com.krf.project.repository.Table3Repository;
import com.krf.project.repository.Table4Repository;
import com.krf.project.repository.Table5Repository;

@Service
public class DemoService {
	
	private final Table1Repository table1Repo;
    private final Table2Repository table2Repo;
    private final Table3Repository table3Repo;
    private final Table4Repository table4Repo;
    private final Table5Repository table5Repo;

    public DemoService(Table1Repository t1, Table2Repository t2, Table3Repository t3,
                       Table4Repository t4, Table5Repository t5) {
        this.table1Repo = t1;
        this.table2Repo = t2;
        this.table3Repo = t3;
        this.table4Repo = t4;
        this.table5Repo = t5;
    }
    
    public void performDbCalls() {
        
        long start = System.currentTimeMillis();

        heavyRead(table1Repo, "Table1", start);
        heavyRead(table2Repo, "Table2", start);
        heavyRead(table3Repo, "Table3", start);
        heavyRead(table4Repo, "Table4", start);
        heavyRead(table5Repo, "Table5", start);

        long total = System.currentTimeMillis() - start;
        System.out.println("🟢 Total Time: " + total + " ms");

		/*
		 * table1Repo.findAll(); logTime("Table1", start);
		 * 
		 * table2Repo.findAll(); logTime("Table2", start);
		 * 
		 * table3Repo.findAll(); logTime("Table3", start);
		 * 
		 * table4Repo.findAll(); logTime("Table4", start);
		 * 
		 * table5Repo.findAll(); logTime("Table5", start);
		 * 
		 * long total = System.currentTimeMillis() - start;
		 * System.out.println("Total Time: " + total + " ms");
		 */
    }
    
    private void heavyRead(JpaRepository<?, ?> repo, String name, long start) {
        try {
            for (int i = 0; i < 5; i++) {
                repo.findAll(); // simulate 5 separate queries
                Thread.sleep(100); // simulate delay per query
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        long now = System.currentTimeMillis();
        System.out.println("✅ Time after " + name + ": " + (now - start) + " ms");
    }
    
    private void logTime(String table, long start) {
        long now = System.currentTimeMillis();
        System.out.println("Time after " + table + ": " + (now - start) + " ms");
    }

}
