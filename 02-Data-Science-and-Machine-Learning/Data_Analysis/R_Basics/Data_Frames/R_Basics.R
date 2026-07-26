# Tutorial 2: Basics of R
# Part 2 Submission Deadline: 9 Sep 2024 9am


## Learning Objectives

# In this tutorial, we will review and practice applying the concepts related to the Basics of R. 
# We will focus mainly on doing simple data manipulations with R objects such as vectors and dataframes. 
# R objects such as matrix and lists which are less used in this course will be covered again later in the course. 

#- Part 1 will be done during the lab session in Week 3. You may save your answers as "T2Lab[matric no].R". You will 
#  need to show your TA your answers to part 1 to earn your lab credits. 
#- Type your answers for questions in Part 2 using R script and save your file as “T2-[matric no].R” (eg if your 
#  matric number is A12345J then save your file as T2-A12345.R) and upload to CANVAS. 
#- You will discuss the answers to questions in Part 2 during the Tutorial session in week 5.

# Note that we use the back ticks (` `) to denote an R object eg `Orange` means Orange is an R object. When you are
# asked to assign an output to `df2`, the R object is simply df2 and not `df2`. 

# We also use the hex sign (#) to denote a comment. Anything that appears after a # on a line will not be executed by R. 
# You can use it to provide comments of your answers. You should also use it to label the question numbers for your 
# answers and to provide any textual answers that are required by the questions.

# Instructions for installing R and R studio
# Go to https://posit.co/download/rstudio-desktop/. 
# Click on the link (https://cran.rstudio.com/) to install R first. Choose the version of R that matches your computer's 
# operating system. 
# Then download and install RStudio Desktop again choosing the version that the OS for your computer.  
# If you are using an older version of MAC OS, please follow the instructions to download an older version of 
# RStudio as the newer versions may not be compatible. 


# Part 1: To be completed in Week 3 Lab

#### 1)	R comes with several built-in data sets. You can learn about the different data sets available from this link 
# (https://stat.ethz.ch/R-manual/R-devel/library/datasets/html/00Index.html). 
# We will start by exploring the built-in dataset called `ToothGrowth`. To find out more about this dataset, type ?ToothGrowth in the R command line. 

# - What do each of the following functions do? (Hint: You may use the Help menu or ?<function> where <function> is the function name e.g. ?summary, to find out) 

# i)	summary()
# ii)	head()
# iii) tail()
# iv)	str()

# Type your answers below. 

# i)	summary() returns a summary of the data
# ii)	head() returns the first rows in the data
# iii) tail() returns the last row in the data
# iv)	str() displays the internal structure of an object

#### 2)	Selecting data
# - There are several variables in `ToothGrowth`. Using Base R and dplyr functions, can you perform (i), (ii) and (iii)? 
# Before you do so, let's create a duplicate of `ToothGrowth` and call it `dfTooth`. 
  
# i)	Extract the column `supp`
# ii)	Extract rows where `supp` is equal to “VC” and `dose` is less than 1 and assign the output to df2
# iii) Extract the values of `len` where `supp` is equal to “VC”
# iv)	Try to perform the above operations (i, ii, iii) again but this time, assign the output to df2.1, df2.2 
#      and df2.3 respectively. 
# v)	Use the `class` function to check the class attribute for each of the outputs. Use `is.data.frame` function to check whether 
# the output is a dataframe or a vector. 
# vi) Use the `slice` function to extract the maximum and minimum values of `len`. Use `slice` to extract the 5th to 10th rows of 
# observations. 

# Type your answers below. 

install.packages("dplyr")
library(dplyr)

dfTooth <- ToothGrowth

#i 

ToothGrowth %>% #using dplyr
  select(supp)
  
#ii  

df2 <- ToothGrowth[ToothGrowth$supp=="VC" & ToothGrowth$dose<1,]

#iii 

subset(ToothGrowth, select = "len", supp=="VC")

#iv

df2.1 <- ToothGrowth %>% select(supp)
df2.2 <- ToothGrowth[ToothGrowth$supp=="VC" & ToothGrowth$dose<1,]
df2.3 <- subset(ToothGrowth, select = "len", supp=="VC")

#v

class(df2.1)
class(df2.2)
class(df2.3)

is.data.frame(df2.1)
is.data.frame(df2.2)
is.data.frame(df2.3)

#vi

dfTooth %>% slice_min(len)
dfTooth %>% slice_max(len)
dfTooth %>% slice_min(5:10)

#### 3) Adding/Removing/Changing data columns for dfTooth data. 
# - i)	Change the variable name from `len` to `length` and assign the output to df3.1
# - ii)	Increase the value of len by 0.5 if supp is equal to OJ and assign the output to df3.2
# - iii) Remove the column `dose` from the data and assign the output to df3.3
# - iv) Increase the value of `dose` by 0.1 for all records and rename `dose` to `dose.new` and assign output to df3.4  
# - v) Create a new variable `high.dose` and assign it a value of "TRUE" if `dose` is more than 1 and "FALSE" if 
#   `dose` is less than or equal to 1. Assign the dataframe with the new variable `high.dose` to df3.5. 
#   Export df3.5 to a csv file. Discuss what is the r code to export as an excel file (.xlsx). 

# Type your answers below. 

# i

df3.1 <- ToothGrowth %>% rename(length = len)
df3.1

# ii

df3.2 <- ToothGrowth %>%
  mutate(len = ifelse(supp == "OJ", len + 0.5, len))
df3.2

# iii

df3.3 <- ToothGrowth %>%
  select(-c(dose))
df3.3

# iv 

df3.4 <- ToothGrowth %>%
  mutate(dose = dose + 0.10) %>% rename(dose.new = dose)
df3.4

# v

df3.5 <- ToothGrowth
df3.5$.highdose[df3.5[,"dose"] > 1] <- "TRUE"
df3.5$.highdose[df3.5[,"dose"] < 1] <- "FALSE"
df3.5

write.csv(df3.5, "df3.5.csv")

# The R code to export is a dataframe the includes whether the dosage is a high does or not.

#### 4) Sorting
# - i)	There are two functions in Base R “sort” and “order” to perform sorting. How do these two functions differ? Try to do a 
#       sort with each function on dfTooth$len.
# - ii)	Using a base R function (e.g. order), how can you sort the dataframe `dfTooth` in decreasing order of `len`? 
# - iii) What dplyr functions can you use to sort `dfTooth` in increasing order of `len`? 
#        Can you also sort the dataframe in decreasing order of `len`?  

# Type your answers below. 

# i

sort(dfTooth$len)

order(dfTooth$len)

# ii

ToothGrowth[order(ToothGrowth$len, decreasing=TRUE),]

# iii

ToothGrowth %>% arrange(desc(len))

#### 5) Factors
# - i)	Check if `supp` is a factor vector. First type dfTooth$supp. What do you observe with the output? 
# - ii)	Next use is.factor() and is.ordered() to check if supp is a factor and if so whether it is an ordered factor. 
# - iii) Now supposed we find that vitamin C (VC) is a superior supplement compared to orange juice (OJ), and we want to order `supp`
#        such that VC is a higher level than OJ, how could we do this? 
  
# Type your answers below. 

# i) 

ToothGrowth$supp

#I notice that it is a factor vector 
  
# ii

is.factor(ToothGrowth$supp)
is.ordered(ToothGrowth$supp)

# It is a factor vector but not ordered

# iii

factor_supp <- factor(ToothGrowth$supp, levels = c("OJ","VC"), ordered =TRUE)
factor_supp

### PART 2 (To be submitted: Total 17 marks)
# For this part of the tutorial, you will be using the R built-in dataset `Lobllolly`. 
# This data records the growth of Loblolly pine trees. 

# The 3 variables are defined as follows:
#  - height: tree height (feet) 
#  - age: tree ages (years)
#  - Seed: seed source for the tree

#### 1) Inspect and Prepare the dataset (4 marks)

# - i) Use the functions you have learnt in Part 1 of this tutorial to inspect the dataset `Loblolly`. Write down the number of 
#       observations and the number of variables in the dataset. For each variable, state the data type (using the class() function). 
#.      (2 marks) For tutorial discussion: what is the level of measurement for each variable? 

Loblolly

summary(Loblolly)
nrow(Loblolly)

class(Loblolly$height)
class(Loblolly$age)
class(Loblolly$Seed)

# Loblolly dataframe has 84 rows (observations) and records 3 variables, the height, age and seed source of the tree. The height of the 
# tree is numeric, age is numeric and seed source is an order factor.

# Nominal, Ordinal, Interval, Ratio:

# - ii) Before we start working on the dataset, let's duplicate a copy of `Loblolly` to `LB`. That is you will have a new R object 
#       `LB` that has the same data as `Loblolly`. In this way, the changes you make will be to `LB` and will not affect the 
#       original `Loblolly` dataset. (0.5 marks)

LB <- Loblolly

# - iii) Type and run the code to extract the 6th row of data. Describe in 1-2 sentences what this row of data is about? (1.5 mark)

LB[6,]

# This row shows the Loblobby pine tree's height, age and seed source that is indexed at the 6th row. Tree 71 is 60.92ft tall, 25 years of age
# and from the 301 seed source.

#### 2) Sorting (4 marks)
# - i)	Using base R, sort `LB` in increasing order of `age`. What is the minimum and maximum age of the trees in the data? (2 marks)

LB[order(LB$age),]

# The minimum age is 3 and maximum age is 25.

# - ii)	Using dplyr, sort `LB` in decreasing order of `age`, followed by increasing order of `height`. Looking at the output, what is 
#       the maximum height for a tree that is 25 years old and the minimum height for a tree that is 15 years old? (2 marks)

LB %>% 
  arrange(desc(age),height)

# Maximum height of a tree that is 25 years old is 64.10ft, 
# minimum height of a tree that is 15 years old is 37.79ft.

#### 3) Variables (3.5 marks)
# - i) Create a new variable `Seed_Cat` and assign it a value of "A" if `Seed` is 301, 303, 305, 307, 309; 
#      "B" if `Seed` is 311, 315, 319, 321; "C" if Seed is 323, 325, 327, 329, 331. (1.5 marks)

LB$Seed_Cat <- ifelse(
  LB$Seed %in% c(301, 303, 305, 307, 309), "A",
  ifelse(
    LB$Seed  %in% c(311, 315, 319, 321), "B",
    ifelse(
      LB$Seed %in% c(323, 325, 327, 329, 331), "C",
      NA
    )
  )
)

LB

# - ii) Suppose we find the variable name `Seed_Cat` hard to understand, could you rename the variable to `Breed`? (0.5 mark)

LB <- LB %>% 
  rename(Breed = Seed_Cat)

LB

# - iii) Check if `Breed` is an ordered factor. If it is not, could you convert it to an ordered factor variable where C > B > A? (1.5 marks) 
#       For tutorial: Discuss the use of `n_distinct` function to identify the number of levels in a factor. 

is.ordered(LB$Breed)

n_distinct(LB$Breed)

LB$Breed <- factor(LB$Breed, levels = c("A","B","C"),ordered=TRUE)

LB$Breed

# You may use dplyr or base R functions for this question part. 

#### 4) Data Extraction (5.5 marks)
# Sometimes we may need to extract some columns or observations from the dataset for analyses or other purpose. So let's try doing that here. 
# - i) Using Base R functions, can you select the observations (or rows) from `LB` where `height` is less than 30. How many trees are shorter 
#      than 30 feet?  (1 mark)

lessThan30 <- LB[LB$height < 30,]
nrow(lessThan30)

# 41 trees are shorter than 30 ft.

# - ii) Using dplyr functions, remove `Seed` column and keep only the observations where `Breed` is A or B and the `age` is greater than or 
#       equal to 20. Assign this output to `LB1`. How many observations are there in `LB1`? (2.5 marks)

LB1 <- LB %>%
  select(-Seed) %>% 
  filter(Breed %in% c("A","B"), 
         age >= 20)

nrow(LB1)

# There are 18 observations in LB1

# - iii) Using LB, extract observations where `age` is less than 20 and keep only columns `age`,`Breed` and `height`. Assign this to `LB2` 
#       and export `LB2` to a csv file. (2 marks)

LB2 <- LB %>%
  select(age,Breed,height) %>% 
  filter(age < 20)

LB2

write.csv(LB2,"LB2.csv")

getwd()



