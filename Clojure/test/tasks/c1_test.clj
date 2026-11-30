(ns tasks.c1-test
  (:require [clojure.test :refer [deftest is]]
            [tasks.c1 :refer [all-words]]))

(deftest example-from-task
  (is (= (set (all-words '("a" "b" "c") 2))
         #{"ab" "ac" "ba" "bc" "ca" "cb"})))

(deftest example-zero-n
  (is (= (set (all-words '("a" "b" "c") 0))
         #{""})))

(deftest example-n-3
  (is (= (set (all-words '("a" "b" "c") 3))
         #{"aba" "abc" "aca" "acb"
           "bab" "bac" "bca" "bcb"
           "cab" "cac" "cba" "cbc"})))

(deftest no-duplicates 
  (let [words (all-words '("a" "b" "c" "d") 4)] 
    (is (= (count words) 
           (count (set words))))))

(deftest count-formula 
  (is (= (* 4 3 3 3) 
         (count (all-words '("a" "b" "c" "d") 4)))))

(deftest one-letter-alphabet 
  (is (= '("a") (all-words '("a") 1))) 
  (is (empty? (all-words '("a") 2))))  