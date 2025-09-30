<template> 


    <div>
        <div class="row card-container">
            <div class="col assignment-card" v-for="assignment in assignments" :key="assignment.assignmentId">
                <div class="assignment-info">
                
                         <div class="assignment-image">
                            <img :src="require('@/assets/a01.png')" alt="Assignment image" class="assignment-img" />
                        </div>

        		<div class="assignment-name"><a :href="'#assignment/' +  assignment.assignmentId"  target="_blank" class="assignment-link">{{ assignment.title }}</a></div>
		  	        		<div class="assignment-detail">{{ assignment.dueDate }}</div>
	  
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
        assignments: Array,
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

.assignment-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.assignment-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.assignment-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.assignment-info {
    margin-top: 0px;
}

.assignment-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.assignment-details p {
    margin-top: 0px;
    text-align: left;
}

.assignment-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.assignment-image {
	height: 200px;

}

.assignment-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
