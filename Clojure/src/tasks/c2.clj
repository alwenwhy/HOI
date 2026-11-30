(ns tasks.c2)

(defn add-number [number table prime]
  (let [primes-here (get table number [])]
    (assoc table number (conj primes-here prime))))

(defn update-table [number table]
  (reduce (fn [t prime] (add-number (+ number prime) t prime))
          (dissoc table number)
          (get table number)))

(defn primes-from [number table] 
  (lazy-seq 
   (if (contains? table number)
     (primes-from (inc number) (update-table number table)) ; составное
     (cons number (primes-from (inc number) (add-number (* number number) table number)))))) ; простое

(def primes (primes-from 2 {}))