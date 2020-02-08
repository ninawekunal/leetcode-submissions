select B.Id from Weather A,weather B 
where B.RecordDate = Date_Add(A.RecordDate,INTERVAL 1 day) and
A.Temperature<B.Temperature;