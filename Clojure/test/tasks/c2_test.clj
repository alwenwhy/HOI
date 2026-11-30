(ns tasks.c2-test
  (:require [clojure.test :refer [deftest is]]
            [tasks.c2 :refer [primes]]))

(defn simple-prime? [n] 
  (and (> n 1) 
       (not-any? (fn [d] (zero? (rem n d))) 
                 (range 2 n))))

(deftest all-primes 
  (is (every? simple-prime? (take 1000 primes))))

(deftest nums-increasing 
  (is (apply < (take 1000 primes))))

(deftest first-ten-primes 
  (is (= '(2 3 5 7 11 13 17 19 23 29) 
         (take 10 primes))))

(deftest compare-slow-algorithm
  (is (= (filter simple-prime? (range 1000)) 
         (take-while (fn [n] (< n 1000)) primes))))