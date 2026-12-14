INSERT INTO conversionexchange (currencyfrom, currencyto, conversion_multiple)
SELECT 'USD', 'INR', 95.00
WHERE NOT EXISTS (
    SELECT 1
    FROM conversionexchange
    WHERE currencyfrom = 'USD' AND currencyto = 'INR'
);
