SELECT 
    p.ID AS PROJECT_ID,
    SUM(w.SALARY) * ((DATE_PART('year', p.FINISH_DATE) - DATE_PART('year', p.START_DATE)) * 12 +
    (DATE_PART('month', p.FINISH_DATE) - DATE_PART('month', p.START_DATE))) AS PRICE
FROM 
    project p
JOIN 
    project_worker pw ON p.ID = pw.PROJECT_ID
JOIN 
    worker w ON pw.WORKER_ID = w.ID
GROUP BY 
    p.ID
ORDER BY 
    PRICE DESC;