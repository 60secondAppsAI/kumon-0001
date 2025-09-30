<template> 


    <div>
        <div class="row card-container">
            <div class="col student-card" v-for="student in students" :key="student.studentId">
                <div class="student-info">
                
                         <div class="student-image">
                            <img :src="require('@/assets/a01.png')" alt="Student image" class="student-img" />
                        </div>

        		<div class="student-name"><a :href="'#student/' +  student.studentId"  target="_blank" class="student-link">{{ student.name }}</a></div>
		  	        		<div class="student-detail">{{ student.age }}</div>
	        		<div class="student-detail">{{ student.contactNumber }}</div>
	  
                </div>
            </div>
        </div>
    </div>
</template>
  
<script>

export default {
    components: {
    },
    props: {
        students: Array,
    },

    methods: {

    },
};
</script>
  
<style scoped>
.card-container {
    display: flex;
    column-gap: 15px;
    flex-wrap: wrap;
    margin: 5px;

}

.card {
    max-width: 230px;

}

.student-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.student-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.student-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.student-info {
    margin-top: 0px;
}

.student-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.student-details p {
    margin-top: 0px;
    text-align: left;
}

.student-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.student-image {
	height: 200px;

}

.student-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
