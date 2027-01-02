-- 코드를 입력하세요
SELECT A.ANIMAL_ID, A.ANIMAL_TYPE, A.NAME
  FROM ANIMAL_INS AS A
  JOIN ANIMAL_OUTS AS B
    ON A.ANIMAL_ID = B.ANIMAL_ID
 WHERE A.SEX_UPON_INTAKE IN (
                             SELECT SEX_UPON_INTAKE
                               FROM ANIMAL_INS
                              WHERE SEX_UPON_INTAKE IN ("Intact Male", "Intact FeMale")
                            )
   AND B.SEX_UPON_OUTCOME IN ("Spayed Female", "Neutered Male")
 ORDER BY A.ANIMAL_ID, A.ANIMAL_TYPE, A.NAME